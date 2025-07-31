package com.satoripop.service;

import com.satoripop.service.dto.FraudDetectionDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.FraudDetection}.
 */
public interface FraudDetectionService {
    /**
     * Save a fraudDetection.
     *
     * @param fraudDetectionDTO the entity to save.
     * @return the persisted entity.
     */
    FraudDetectionDTO save(FraudDetectionDTO fraudDetectionDTO);

    /**
     * Updates a fraudDetection.
     *
     * @param fraudDetectionDTO the entity to update.
     * @return the persisted entity.
     */
    FraudDetectionDTO update(FraudDetectionDTO fraudDetectionDTO);

    /**
     * Partially updates a fraudDetection.
     *
     * @param fraudDetectionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FraudDetectionDTO> partialUpdate(FraudDetectionDTO fraudDetectionDTO);

    /**
     * Get the "id" fraudDetection.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FraudDetectionDTO> findOne(Long id);

    /**
     * Delete the "id" fraudDetection.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
