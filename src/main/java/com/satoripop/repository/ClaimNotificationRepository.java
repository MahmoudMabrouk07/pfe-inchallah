package com.satoripop.repository;

import com.satoripop.domain.ClaimNotification;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ClaimNotification entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ClaimNotificationRepository extends JpaRepository<ClaimNotification, Long>, JpaSpecificationExecutor<ClaimNotification> {}
