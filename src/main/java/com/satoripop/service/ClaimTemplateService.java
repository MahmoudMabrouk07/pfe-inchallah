package com.satoripop.service;

import com.satoripop.service.dto.ClaimTemplateDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.ClaimTemplate}.
 */
public interface ClaimTemplateService {
    /**
     * Save a claimTemplate.
     *
     * @param claimTemplateDTO the entity to save.
     * @return the persisted entity.
     */
    ClaimTemplateDTO save(ClaimTemplateDTO claimTemplateDTO);

    /**
     * Updates a claimTemplate.
     *
     * @param claimTemplateDTO the entity to update.
     * @return the persisted entity.
     */
    ClaimTemplateDTO update(ClaimTemplateDTO claimTemplateDTO);

    /**
     * Partially updates a claimTemplate.
     *
     * @param claimTemplateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ClaimTemplateDTO> partialUpdate(ClaimTemplateDTO claimTemplateDTO);

    /**
     * Get all the ClaimTemplateDTO where Claim is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<ClaimTemplateDTO> findAllWhereClaimIsNull();

    /**
     * Get the "id" claimTemplate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ClaimTemplateDTO> findOne(Long id);

    /**
     * Delete the "id" claimTemplate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
