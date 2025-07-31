package com.satoripop.repository;

import com.satoripop.domain.ClaimTemplate;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ClaimTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ClaimTemplateRepository extends JpaRepository<ClaimTemplate, Long>, JpaSpecificationExecutor<ClaimTemplate> {}
