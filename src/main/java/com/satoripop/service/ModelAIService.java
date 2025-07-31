package com.satoripop.service;

import com.satoripop.service.dto.ModelAIDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.ModelAI}.
 */
public interface ModelAIService {
    /**
     * Save a modelAI.
     *
     * @param modelAIDTO the entity to save.
     * @return the persisted entity.
     */
    ModelAIDTO save(ModelAIDTO modelAIDTO);

    /**
     * Updates a modelAI.
     *
     * @param modelAIDTO the entity to update.
     * @return the persisted entity.
     */
    ModelAIDTO update(ModelAIDTO modelAIDTO);

    /**
     * Partially updates a modelAI.
     *
     * @param modelAIDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ModelAIDTO> partialUpdate(ModelAIDTO modelAIDTO);

    /**
     * Get the "id" modelAI.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ModelAIDTO> findOne(Long id);

    /**
     * Delete the "id" modelAI.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
