package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.TemplateNotification;
import com.satoripop.repository.TemplateNotificationRepository;
import com.satoripop.service.criteria.TemplateNotificationCriteria;
import com.satoripop.service.dto.TemplateNotificationDTO;
import com.satoripop.service.mapper.TemplateNotificationMapper;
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
 * Service for executing complex queries for {@link TemplateNotification} entities in the database.
 * The main input is a {@link TemplateNotificationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TemplateNotificationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TemplateNotificationQueryService extends QueryService<TemplateNotification> {

    private static final Logger LOG = LoggerFactory.getLogger(TemplateNotificationQueryService.class);

    private final TemplateNotificationRepository templateNotificationRepository;

    private final TemplateNotificationMapper templateNotificationMapper;

    public TemplateNotificationQueryService(
        TemplateNotificationRepository templateNotificationRepository,
        TemplateNotificationMapper templateNotificationMapper
    ) {
        this.templateNotificationRepository = templateNotificationRepository;
        this.templateNotificationMapper = templateNotificationMapper;
    }

    /**
     * Return a {@link Page} of {@link TemplateNotificationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TemplateNotificationDTO> findByCriteria(TemplateNotificationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TemplateNotification> specification = createSpecification(criteria);
        return templateNotificationRepository.findAll(specification, page).map(templateNotificationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TemplateNotificationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TemplateNotification> specification = createSpecification(criteria);
        return templateNotificationRepository.count(specification);
    }

    /**
     * Function to convert {@link TemplateNotificationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TemplateNotification> createSpecification(TemplateNotificationCriteria criteria) {
        Specification<TemplateNotification> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), TemplateNotification_.id),
                buildStringSpecification(criteria.getName(), TemplateNotification_.name),
                buildStringSpecification(criteria.getType(), TemplateNotification_.type),
                buildSpecification(criteria.getNotificationChannelId(), root ->
                    root.join(TemplateNotification_.notificationChannels, JoinType.LEFT).get(NotificationChannel_.id)
                ),
                buildSpecification(criteria.getNotificationChannelTemplateId(), root ->
                    root.join(TemplateNotification_.notificationChannelTemplates, JoinType.LEFT).get(NotificationChannelTemplate_.id)
                )
            );
        }
        return specification;
    }
}
