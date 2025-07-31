package com.satoripop.service;

import com.satoripop.service.dto.NotificationChannelDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.NotificationChannel}.
 */
public interface NotificationChannelService {
    /**
     * Save a notificationChannel.
     *
     * @param notificationChannelDTO the entity to save.
     * @return the persisted entity.
     */
    NotificationChannelDTO save(NotificationChannelDTO notificationChannelDTO);

    /**
     * Updates a notificationChannel.
     *
     * @param notificationChannelDTO the entity to update.
     * @return the persisted entity.
     */
    NotificationChannelDTO update(NotificationChannelDTO notificationChannelDTO);

    /**
     * Partially updates a notificationChannel.
     *
     * @param notificationChannelDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<NotificationChannelDTO> partialUpdate(NotificationChannelDTO notificationChannelDTO);

    /**
     * Get the "id" notificationChannel.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<NotificationChannelDTO> findOne(Long id);

    /**
     * Delete the "id" notificationChannel.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
