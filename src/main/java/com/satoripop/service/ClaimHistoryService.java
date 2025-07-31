package com.satoripop.service;

import com.satoripop.service.dto.ClaimHistoryDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.ClaimHistory}.
 */
public interface ClaimHistoryService {
    /**
     * Save a claimHistory.
     *
     * @param claimHistoryDTO the entity to save.
     * @return the persisted entity.
     */
    ClaimHistoryDTO save(ClaimHistoryDTO claimHistoryDTO);

    /**
     * Updates a claimHistory.
     *
     * @param claimHistoryDTO the entity to update.
     * @return the persisted entity.
     */
    ClaimHistoryDTO update(ClaimHistoryDTO claimHistoryDTO);

    /**
     * Partially updates a claimHistory.
     *
     * @param claimHistoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ClaimHistoryDTO> partialUpdate(ClaimHistoryDTO claimHistoryDTO);

    /**
     * Get the "id" claimHistory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ClaimHistoryDTO> findOne(Long id);

    /**
     * Delete the "id" claimHistory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
