package com.satoripop.repository;

import com.satoripop.domain.Gate;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Gate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface GateRepository extends JpaRepository<Gate, Long>, JpaSpecificationExecutor<Gate> {}
