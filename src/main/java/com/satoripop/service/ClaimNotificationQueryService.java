package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.ClaimNotification;
import com.satoripop.repository.ClaimNotificationRepository;
import com.satoripop.service.criteria.ClaimNotificationCriteria;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.service.mapper.ClaimNotificationMapper;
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
 * Service for executing complex queries for {@link ClaimNotification} entities in the database.
 * The main input is a {@link ClaimNotificationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ClaimNotificationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ClaimNotificationQueryService extends QueryService<ClaimNotification> {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimNotificationQueryService.class);

    private final ClaimNotificationRepository claimNotificationRepository;

    private final ClaimNotificationMapper claimNotificationMapper;

    public ClaimNotificationQueryService(
        ClaimNotificationRepository claimNotificationRepository,
        ClaimNotificationMapper claimNotificationMapper
    ) {
        this.claimNotificationRepository = claimNotificationRepository;
        this.claimNotificationMapper = claimNotificationMapper;
    }

    /**
     * Return a {@link Page} of {@link ClaimNotificationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ClaimNotificationDTO> findByCriteria(ClaimNotificationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ClaimNotification> specification = createSpecification(criteria);
        return claimNotificationRepository.findAll(specification, page).map(claimNotificationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ClaimNotificationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ClaimNotification> specification = createSpecification(criteria);
        return claimNotificationRepository.count(specification);
    }

    /**
     * Function to convert {@link ClaimNotificationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ClaimNotification> createSpecification(ClaimNotificationCriteria criteria) {
        Specification<ClaimNotification> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), ClaimNotification_.id),
                buildStringSpecification(criteria.getMessage(), ClaimNotification_.message),
                buildRangeSpecification(criteria.getSentDate(), ClaimNotification_.sentDate),
                buildStringSpecification(criteria.getType(), ClaimNotification_.type),
                buildSpecification(criteria.getNotificationChannelTemplateId(), root ->
                    root.join(ClaimNotification_.notificationChannelTemplates, JoinType.LEFT).get(NotificationChannelTemplate_.id)
                ),
                buildSpecification(criteria.getClaimId(), root -> root.join(ClaimNotification_.claim, JoinType.LEFT).get(Claim_.id)),
                buildSpecification(criteria.getCustomerId(), root -> root.join(ClaimNotification_.customer, JoinType.LEFT).get(Customer_.id)
                ),
                buildSpecification(criteria.getAgentId(), root -> root.join(ClaimNotification_.agent, JoinType.LEFT).get(Agent_.id)),
                buildSpecification(criteria.getAdministratorId(), root ->
                    root.join(ClaimNotification_.administrator, JoinType.LEFT).get(Administrator_.id)
                )
            );
        }
        return specification;
    }
}
