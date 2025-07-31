package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.Claim;
import com.satoripop.repository.ClaimRepository;
import com.satoripop.service.criteria.ClaimCriteria;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.mapper.ClaimMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Claim} entities in the database.
 * The main input is a {@link ClaimCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ClaimDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ClaimQueryService extends QueryService<Claim> {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimQueryService.class);

    private final ClaimRepository claimRepository;

    private final ClaimMapper claimMapper;

    public ClaimQueryService(ClaimRepository claimRepository, ClaimMapper claimMapper) {
        this.claimRepository = claimRepository;
        this.claimMapper = claimMapper;
    }

    /**
     * Return a {@link Page} of {@link ClaimDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ClaimDTO> findByCriteria(ClaimCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Claim> specification = createSpecification(criteria);
        return claimRepository.findAll(specification, page).map(claimMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ClaimCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Claim> specification = createSpecification(criteria);
        return claimRepository.count(specification);
    }

    /**
     * Function to convert {@link ClaimCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Claim> createSpecification(ClaimCriteria criteria) {
        Specification<Claim> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Claim_.id),
                buildStringSpecification(criteria.getTitle(), Claim_.title),
                buildStringSpecification(criteria.getDescription(), Claim_.description),
                buildSpecification(criteria.getPriority(), Claim_.priority),
                buildSpecification(criteria.getStatus(), Claim_.status),
                buildStringSpecification(criteria.getType(), Claim_.type),
                buildRangeSpecification(criteria.getSubmissionDate(), Claim_.submissionDate),
                buildRangeSpecification(criteria.getResolutionDate(), Claim_.resolutionDate),
                buildSpecification(criteria.getFraudConfirmed(), Claim_.fraudConfirmed),
                buildSpecification(criteria.getClaimTemplateId(), root ->
                    root.join(Claim_.claimTemplate, JoinType.LEFT).get(ClaimTemplate_.id)
                ),
                buildSpecification(criteria.getDocumentId(), root -> root.join(Claim_.documents, JoinType.LEFT).get(Document_.id)),
                buildSpecification(criteria.getClaimNotificationId(), root ->
                    root.join(Claim_.claimNotifications, JoinType.LEFT).get(ClaimNotification_.id)
                ),
                buildSpecification(criteria.getCustomerId(), root -> root.join(Claim_.customer, JoinType.LEFT).get(Customer_.id)),
                buildSpecification(criteria.getAgentId(), root -> root.join(Claim_.agent, JoinType.LEFT).get(Agent_.id)),
                buildSpecification(criteria.getAdministratorId(), root ->
                    root.join(Claim_.administrator, JoinType.LEFT).get(Administrator_.id)
                ),
                buildSpecification(criteria.getModelAIId(), root -> root.join(Claim_.modelAI, JoinType.LEFT).get(ModelAI_.id)),
                buildSpecification(criteria.getWorkflowInstanceId(), root ->
                    root.join(Claim_.workflowInstances, JoinType.LEFT).get(WorkflowInstance_.id)
                )
            );
        }
        return specification;
    }
}
