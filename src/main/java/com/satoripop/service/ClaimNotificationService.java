package com.satoripop.service;

import com.satoripop.service.dto.ClaimNotificationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.ClaimNotification}.
 */
public interface ClaimNotificationService {
    /**
     * Save a claimNotification.
     *
     * @param claimNotificationDTO the entity to save.
     * @return the persisted entity.
     */
    ClaimNotificationDTO save(ClaimNotificationDTO claimNotificationDTO);

    /**
     * Updates a claimNotification.
     *
     * @param claimNotificationDTO the entity to update.
     * @return the persisted entity.
     */
    ClaimNotificationDTO update(ClaimNotificationDTO claimNotificationDTO);

    /**
     * Partially updates a claimNotification.
     *
     * @param claimNotificationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ClaimNotificationDTO> partialUpdate(ClaimNotificationDTO claimNotificationDTO);

    /**
     * Get the "id" claimNotification.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ClaimNotificationDTO> findOne(Long id);

    /**
     * Delete the "id" claimNotification.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
