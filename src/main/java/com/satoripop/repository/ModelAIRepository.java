package com.satoripop.repository;

import com.satoripop.domain.ModelAI;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ModelAI entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ModelAIRepository extends JpaRepository<ModelAI, Long>, JpaSpecificationExecutor<ModelAI> {}
