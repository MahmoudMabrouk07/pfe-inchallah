package com.satoripop.repository;

import com.satoripop.domain.FieldTemplate;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FieldTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FieldTemplateRepository extends JpaRepository<FieldTemplate, Long>, JpaSpecificationExecutor<FieldTemplate> {}
