package com.satoripop.repository;

import com.satoripop.domain.TemplateNotification;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TemplateNotification entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TemplateNotificationRepository
    extends JpaRepository<TemplateNotification, Long>, JpaSpecificationExecutor<TemplateNotification> {}
