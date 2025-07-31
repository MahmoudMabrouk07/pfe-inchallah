package com.satoripop.service;

import com.satoripop.service.dto.FieldTemplateDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.FieldTemplate}.
 */
public interface FieldTemplateService {
    /**
     * Save a fieldTemplate.
     *
     * @param fieldTemplateDTO the entity to save.
     * @return the persisted entity.
     */
    FieldTemplateDTO save(FieldTemplateDTO fieldTemplateDTO);

    /**
     * Updates a fieldTemplate.
     *
     * @param fieldTemplateDTO the entity to update.
     * @return the persisted entity.
     */
    FieldTemplateDTO update(FieldTemplateDTO fieldTemplateDTO);

    /**
     * Partially updates a fieldTemplate.
     *
     * @param fieldTemplateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FieldTemplateDTO> partialUpdate(FieldTemplateDTO fieldTemplateDTO);

    /**
     * Get the "id" fieldTemplate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FieldTemplateDTO> findOne(Long id);

    /**
     * Delete the "id" fieldTemplate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
