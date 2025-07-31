package com.satoripop.service;

import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.NotificationChannelTemplate}.
 */
public interface NotificationChannelTemplateService {
    /**
     * Save a notificationChannelTemplate.
     *
     * @param notificationChannelTemplateDTO the entity to save.
     * @return the persisted entity.
     */
    NotificationChannelTemplateDTO save(NotificationChannelTemplateDTO notificationChannelTemplateDTO);

    /**
     * Updates a notificationChannelTemplate.
     *
     * @param notificationChannelTemplateDTO the entity to update.
     * @return the persisted entity.
     */
    NotificationChannelTemplateDTO update(NotificationChannelTemplateDTO notificationChannelTemplateDTO);

    /**
     * Partially updates a notificationChannelTemplate.
     *
     * @param notificationChannelTemplateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<NotificationChannelTemplateDTO> partialUpdate(NotificationChannelTemplateDTO notificationChannelTemplateDTO);

    /**
     * Get the "id" notificationChannelTemplate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<NotificationChannelTemplateDTO> findOne(Long id);

    /**
     * Delete the "id" notificationChannelTemplate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
