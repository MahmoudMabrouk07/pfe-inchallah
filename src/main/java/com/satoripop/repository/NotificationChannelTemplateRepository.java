package com.satoripop.repository;

import com.satoripop.domain.NotificationChannelTemplate;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the NotificationChannelTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface NotificationChannelTemplateRepository
    extends JpaRepository<NotificationChannelTemplate, Long>, JpaSpecificationExecutor<NotificationChannelTemplate> {}
