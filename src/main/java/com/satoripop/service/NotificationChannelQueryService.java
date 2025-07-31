package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.NotificationChannel;
import com.satoripop.repository.NotificationChannelRepository;
import com.satoripop.service.criteria.NotificationChannelCriteria;
import com.satoripop.service.dto.NotificationChannelDTO;
import com.satoripop.service.mapper.NotificationChannelMapper;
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
 * Service for executing complex queries for {@link NotificationChannel} entities in the database.
 * The main input is a {@link NotificationChannelCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link NotificationChannelDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class NotificationChannelQueryService extends QueryService<NotificationChannel> {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelQueryService.class);

    private final NotificationChannelRepository notificationChannelRepository;

    private final NotificationChannelMapper notificationChannelMapper;

    public NotificationChannelQueryService(
        NotificationChannelRepository notificationChannelRepository,
        NotificationChannelMapper notificationChannelMapper
    ) {
        this.notificationChannelRepository = notificationChannelRepository;
        this.notificationChannelMapper = notificationChannelMapper;
    }

    /**
     * Return a {@link Page} of {@link NotificationChannelDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<NotificationChannelDTO> findByCriteria(NotificationChannelCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<NotificationChannel> specification = createSpecification(criteria);
        return notificationChannelRepository.findAll(specification, page).map(notificationChannelMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(NotificationChannelCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<NotificationChannel> specification = createSpecification(criteria);
        return notificationChannelRepository.count(specification);
    }

    /**
     * Function to convert {@link NotificationChannelCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<NotificationChannel> createSpecification(NotificationChannelCriteria criteria) {
        Specification<NotificationChannel> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), NotificationChannel_.id),
                buildStringSpecification(criteria.getNotificationType(), NotificationChannel_.notificationType),
                buildStringSpecification(criteria.getConfiguration(), NotificationChannel_.configuration),
                buildSpecification(criteria.getTemplateNotificationId(), root ->
                    root.join(NotificationChannel_.templateNotification, JoinType.LEFT).get(TemplateNotification_.id)
                ),
                buildSpecification(criteria.getNotificationChannelTemplateId(), root ->
                    root.join(NotificationChannel_.notificationChannelTemplates, JoinType.LEFT).get(NotificationChannelTemplate_.id)
                )
            );
        }
        return specification;
    }
}
