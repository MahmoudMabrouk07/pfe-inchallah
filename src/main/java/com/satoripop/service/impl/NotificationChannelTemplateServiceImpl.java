package com.satoripop.service.impl;

import com.satoripop.domain.NotificationChannelTemplate;
import com.satoripop.repository.NotificationChannelTemplateRepository;
import com.satoripop.service.NotificationChannelTemplateService;
import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import com.satoripop.service.mapper.NotificationChannelTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.NotificationChannelTemplate}.
 */
@Service
@Transactional
public class NotificationChannelTemplateServiceImpl implements NotificationChannelTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelTemplateServiceImpl.class);

    private final NotificationChannelTemplateRepository notificationChannelTemplateRepository;

    private final NotificationChannelTemplateMapper notificationChannelTemplateMapper;

    public NotificationChannelTemplateServiceImpl(
        NotificationChannelTemplateRepository notificationChannelTemplateRepository,
        NotificationChannelTemplateMapper notificationChannelTemplateMapper
    ) {
        this.notificationChannelTemplateRepository = notificationChannelTemplateRepository;
        this.notificationChannelTemplateMapper = notificationChannelTemplateMapper;
    }

    @Override
    public NotificationChannelTemplateDTO save(NotificationChannelTemplateDTO notificationChannelTemplateDTO) {
        LOG.debug("Request to save NotificationChannelTemplate : {}", notificationChannelTemplateDTO);
        NotificationChannelTemplate notificationChannelTemplate = notificationChannelTemplateMapper.toEntity(
            notificationChannelTemplateDTO
        );
        notificationChannelTemplate = notificationChannelTemplateRepository.save(notificationChannelTemplate);
        return notificationChannelTemplateMapper.toDto(notificationChannelTemplate);
    }

    @Override
    public NotificationChannelTemplateDTO update(NotificationChannelTemplateDTO notificationChannelTemplateDTO) {
        LOG.debug("Request to update NotificationChannelTemplate : {}", notificationChannelTemplateDTO);
        NotificationChannelTemplate notificationChannelTemplate = notificationChannelTemplateMapper.toEntity(
            notificationChannelTemplateDTO
        );
        notificationChannelTemplate = notificationChannelTemplateRepository.save(notificationChannelTemplate);
        return notificationChannelTemplateMapper.toDto(notificationChannelTemplate);
    }

    @Override
    public Optional<NotificationChannelTemplateDTO> partialUpdate(NotificationChannelTemplateDTO notificationChannelTemplateDTO) {
        LOG.debug("Request to partially update NotificationChannelTemplate : {}", notificationChannelTemplateDTO);

        return notificationChannelTemplateRepository
            .findById(notificationChannelTemplateDTO.getId())
            .map(existingNotificationChannelTemplate -> {
                notificationChannelTemplateMapper.partialUpdate(existingNotificationChannelTemplate, notificationChannelTemplateDTO);

                return existingNotificationChannelTemplate;
            })
            .map(notificationChannelTemplateRepository::save)
            .map(notificationChannelTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NotificationChannelTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get NotificationChannelTemplate : {}", id);
        return notificationChannelTemplateRepository.findById(id).map(notificationChannelTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete NotificationChannelTemplate : {}", id);
        notificationChannelTemplateRepository.deleteById(id);
    }
}
