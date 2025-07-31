package com.satoripop.repository;

import com.satoripop.domain.FraudDetection;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FraudDetection entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FraudDetectionRepository extends JpaRepository<FraudDetection, Long>, JpaSpecificationExecutor<FraudDetection> {}
