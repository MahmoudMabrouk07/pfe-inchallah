package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.ClaimTemplate;
import com.satoripop.repository.ClaimTemplateRepository;
import com.satoripop.service.criteria.ClaimTemplateCriteria;
import com.satoripop.service.dto.ClaimTemplateDTO;
import com.satoripop.service.mapper.ClaimTemplateMapper;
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
 * Service for executing complex queries for {@link ClaimTemplate} entities in the database.
 * The main input is a {@link ClaimTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ClaimTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ClaimTemplateQueryService extends QueryService<ClaimTemplate> {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimTemplateQueryService.class);

    private final ClaimTemplateRepository claimTemplateRepository;

    private final ClaimTemplateMapper claimTemplateMapper;

    public ClaimTemplateQueryService(ClaimTemplateRepository claimTemplateRepository, ClaimTemplateMapper claimTemplateMapper) {
        this.claimTemplateRepository = claimTemplateRepository;
        this.claimTemplateMapper = claimTemplateMapper;
    }

    /**
     * Return a {@link Page} of {@link ClaimTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ClaimTemplateDTO> findByCriteria(ClaimTemplateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ClaimTemplate> specification = createSpecification(criteria);
        return claimTemplateRepository.findAll(specification, page).map(claimTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ClaimTemplateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ClaimTemplate> specification = createSpecification(criteria);
        return claimTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link ClaimTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ClaimTemplate> createSpecification(ClaimTemplateCriteria criteria) {
        Specification<ClaimTemplate> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), ClaimTemplate_.id),
                buildStringSpecification(criteria.getName(), ClaimTemplate_.name),
                buildStringSpecification(criteria.getType(), ClaimTemplate_.type),
                buildSpecification(criteria.getFieldTemplateId(), root ->
                    root.join(ClaimTemplate_.fieldTemplates, JoinType.LEFT).get(FieldTemplate_.id)
                ),
                buildSpecification(criteria.getClaimId(), root -> root.join(ClaimTemplate_.claim, JoinType.LEFT).get(Claim_.id))
            );
        }
        return specification;
    }
}
