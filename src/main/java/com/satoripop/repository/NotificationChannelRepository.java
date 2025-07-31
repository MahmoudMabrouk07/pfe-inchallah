package com.satoripop.repository;

import com.satoripop.domain.NotificationChannel;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the NotificationChannel entity.
 */
@SuppressWarnings("unused")
@Repository
public interface NotificationChannelRepository
    extends JpaRepository<NotificationChannel, Long>, JpaSpecificationExecutor<NotificationChannel> {}
