package com.satoripop.repository;

import com.satoripop.domain.ClaimHistory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ClaimHistory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ClaimHistoryRepository extends JpaRepository<ClaimHistory, Long>, JpaSpecificationExecutor<ClaimHistory> {}
