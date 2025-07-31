package com.satoripop.service.impl;

import com.satoripop.domain.TemplateNotification;
import com.satoripop.repository.TemplateNotificationRepository;
import com.satoripop.service.TemplateNotificationService;
import com.satoripop.service.dto.TemplateNotificationDTO;
import com.satoripop.service.mapper.TemplateNotificationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.TemplateNotification}.
 */
@Service
@Transactional
public class TemplateNotificationServiceImpl implements TemplateNotificationService {

    private static final Logger LOG = LoggerFactory.getLogger(TemplateNotificationServiceImpl.class);

    private final TemplateNotificationRepository templateNotificationRepository;

    private final TemplateNotificationMapper templateNotificationMapper;

    public TemplateNotificationServiceImpl(
        TemplateNotificationRepository templateNotificationRepository,
        TemplateNotificationMapper templateNotificationMapper
    ) {
        this.templateNotificationRepository = templateNotificationRepository;
        this.templateNotificationMapper = templateNotificationMapper;
    }

    @Override
    public TemplateNotificationDTO save(TemplateNotificationDTO templateNotificationDTO) {
        LOG.debug("Request to save TemplateNotification : {}", templateNotificationDTO);
        TemplateNotification templateNotification = templateNotificationMapper.toEntity(templateNotificationDTO);
        templateNotification = templateNotificationRepository.save(templateNotification);
        return templateNotificationMapper.toDto(templateNotification);
    }

    @Override
    public TemplateNotificationDTO update(TemplateNotificationDTO templateNotificationDTO) {
        LOG.debug("Request to update TemplateNotification : {}", templateNotificationDTO);
        TemplateNotification templateNotification = templateNotificationMapper.toEntity(templateNotificationDTO);
        templateNotification = templateNotificationRepository.save(templateNotification);
        return templateNotificationMapper.toDto(templateNotification);
    }

    @Override
    public Optional<TemplateNotificationDTO> partialUpdate(TemplateNotificationDTO templateNotificationDTO) {
        LOG.debug("Request to partially update TemplateNotification : {}", templateNotificationDTO);

        return templateNotificationRepository
            .findById(templateNotificationDTO.getId())
            .map(existingTemplateNotification -> {
                templateNotificationMapper.partialUpdate(existingTemplateNotification, templateNotificationDTO);

                return existingTemplateNotification;
            })
            .map(templateNotificationRepository::save)
            .map(templateNotificationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TemplateNotificationDTO> findOne(Long id) {
        LOG.debug("Request to get TemplateNotification : {}", id);
        return templateNotificationRepository.findById(id).map(templateNotificationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TemplateNotification : {}", id);
        templateNotificationRepository.deleteById(id);
    }
}
