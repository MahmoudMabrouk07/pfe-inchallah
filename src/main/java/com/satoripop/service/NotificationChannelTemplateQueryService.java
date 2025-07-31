package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.NotificationChannelTemplate;
import com.satoripop.repository.NotificationChannelTemplateRepository;
import com.satoripop.service.criteria.NotificationChannelTemplateCriteria;
import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import com.satoripop.service.mapper.NotificationChannelTemplateMapper;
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
 * Service for executing complex queries for {@link NotificationChannelTemplate} entities in the database.
 * The main input is a {@link NotificationChannelTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link NotificationChannelTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class NotificationChannelTemplateQueryService extends QueryService<NotificationChannelTemplate> {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelTemplateQueryService.class);

    private final NotificationChannelTemplateRepository notificationChannelTemplateRepository;

    private final NotificationChannelTemplateMapper notificationChannelTemplateMapper;

    public NotificationChannelTemplateQueryService(
        NotificationChannelTemplateRepository notificationChannelTemplateRepository,
        NotificationChannelTemplateMapper notificationChannelTemplateMapper
    ) {
        this.notificationChannelTemplateRepository = notificationChannelTemplateRepository;
        this.notificationChannelTemplateMapper = notificationChannelTemplateMapper;
    }

    /**
     * Return a {@link Page} of {@link NotificationChannelTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<NotificationChannelTemplateDTO> findByCriteria(NotificationChannelTemplateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<NotificationChannelTemplate> specification = createSpecification(criteria);
        return notificationChannelTemplateRepository.findAll(specification, page).map(notificationChannelTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(NotificationChannelTemplateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<NotificationChannelTemplate> specification = createSpecification(criteria);
        return notificationChannelTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link NotificationChannelTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<NotificationChannelTemplate> createSpecification(NotificationChannelTemplateCriteria criteria) {
        Specification<NotificationChannelTemplate> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), NotificationChannelTemplate_.id),
                buildRangeSpecification(criteria.getNotificationId(), NotificationChannelTemplate_.notificationId),
                buildRangeSpecification(criteria.getChannelNotificationId(), NotificationChannelTemplate_.channelNotificationId),
                buildSpecification(criteria.getNotificationChannelId(), root ->
                    root.join(NotificationChannelTemplate_.notificationChannel, JoinType.LEFT).get(NotificationChannel_.id)
                ),
                buildSpecification(criteria.getTemplateNotificationId(), root ->
                    root.join(NotificationChannelTemplate_.templateNotification, JoinType.LEFT).get(TemplateNotification_.id)
                ),
                buildSpecification(criteria.getClaimNotificationId(), root ->
                    root.join(NotificationChannelTemplate_.claimNotification, JoinType.LEFT).get(ClaimNotification_.id)
                )
            );
        }
        return specification;
    }
}
