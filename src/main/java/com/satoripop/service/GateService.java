package com.satoripop.service;

import com.satoripop.service.dto.GateDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.Gate}.
 */
public interface GateService {
    /**
     * Save a gate.
     *
     * @param gateDTO the entity to save.
     * @return the persisted entity.
     */
    GateDTO save(GateDTO gateDTO);

    /**
     * Updates a gate.
     *
     * @param gateDTO the entity to update.
     * @return the persisted entity.
     */
    GateDTO update(GateDTO gateDTO);

    /**
     * Partially updates a gate.
     *
     * @param gateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<GateDTO> partialUpdate(GateDTO gateDTO);

    /**
     * Get the "id" gate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<GateDTO> findOne(Long id);

    /**
     * Delete the "id" gate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
