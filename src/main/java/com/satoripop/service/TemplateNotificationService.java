package com.satoripop.service;

import com.satoripop.service.dto.TemplateNotificationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.satoripop.domain.TemplateNotification}.
 */
public interface TemplateNotificationService {
    /**
     * Save a templateNotification.
     *
     * @param templateNotificationDTO the entity to save.
     * @return the persisted entity.
     */
    TemplateNotificationDTO save(TemplateNotificationDTO templateNotificationDTO);

    /**
     * Updates a templateNotification.
     *
     * @param templateNotificationDTO the entity to update.
     * @return the persisted entity.
     */
    TemplateNotificationDTO update(TemplateNotificationDTO templateNotificationDTO);

    /**
     * Partially updates a templateNotification.
     *
     * @param templateNotificationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TemplateNotificationDTO> partialUpdate(TemplateNotificationDTO templateNotificationDTO);

    /**
     * Get the "id" templateNotification.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TemplateNotificationDTO> findOne(Long id);

    /**
     * Delete the "id" templateNotification.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
