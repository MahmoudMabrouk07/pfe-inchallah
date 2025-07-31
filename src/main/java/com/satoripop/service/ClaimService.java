package com.satoripop.service;

import com.satoripop.service.dto.ClaimDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.Claim}.
 */
public interface ClaimService {
    /**
     * Save a claim.
     *
     * @param claimDTO the entity to save.
     * @return the persisted entity.
     */
    ClaimDTO save(ClaimDTO claimDTO);

    /**
     * Updates a claim.
     *
     * @param claimDTO the entity to update.
     * @return the persisted entity.
     */
    ClaimDTO update(ClaimDTO claimDTO);

    /**
     * Partially updates a claim.
     *
     * @param claimDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ClaimDTO> partialUpdate(ClaimDTO claimDTO);

    /**
     * Get the "id" claim.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ClaimDTO> findOne(Long id);

    /**
     * Delete the "id" claim.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
