package com.satoripop.service.impl;

import com.satoripop.domain.NotificationChannel;
import com.satoripop.repository.NotificationChannelRepository;
import com.satoripop.service.NotificationChannelService;
import com.satoripop.service.dto.NotificationChannelDTO;
import com.satoripop.service.mapper.NotificationChannelMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.NotificationChannel}.
 */
@Service
@Transactional
public class NotificationChannelServiceImpl implements NotificationChannelService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelServiceImpl.class);

    private final NotificationChannelRepository notificationChannelRepository;

    private final NotificationChannelMapper notificationChannelMapper;

    public NotificationChannelServiceImpl(
        NotificationChannelRepository notificationChannelRepository,
        NotificationChannelMapper notificationChannelMapper
    ) {
        this.notificationChannelRepository = notificationChannelRepository;
        this.notificationChannelMapper = notificationChannelMapper;
    }

    @Override
    public NotificationChannelDTO save(NotificationChannelDTO notificationChannelDTO) {
        LOG.debug("Request to save NotificationChannel : {}", notificationChannelDTO);
        NotificationChannel notificationChannel = notificationChannelMapper.toEntity(notificationChannelDTO);
        notificationChannel = notificationChannelRepository.save(notificationChannel);
        return notificationChannelMapper.toDto(notificationChannel);
    }

    @Override
    public NotificationChannelDTO update(NotificationChannelDTO notificationChannelDTO) {
        LOG.debug("Request to update NotificationChannel : {}", notificationChannelDTO);
        NotificationChannel notificationChannel = notificationChannelMapper.toEntity(notificationChannelDTO);
        notificationChannel = notificationChannelRepository.save(notificationChannel);
        return notificationChannelMapper.toDto(notificationChannel);
    }

    @Override
    public Optional<NotificationChannelDTO> partialUpdate(NotificationChannelDTO notificationChannelDTO) {
        LOG.debug("Request to partially update NotificationChannel : {}", notificationChannelDTO);

        return notificationChannelRepository
            .findById(notificationChannelDTO.getId())
            .map(existingNotificationChannel -> {
                notificationChannelMapper.partialUpdate(existingNotificationChannel, notificationChannelDTO);

                return existingNotificationChannel;
            })
            .map(notificationChannelRepository::save)
            .map(notificationChannelMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NotificationChannelDTO> findOne(Long id) {
        LOG.debug("Request to get NotificationChannel : {}", id);
        return notificationChannelRepository.findById(id).map(notificationChannelMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete NotificationChannel : {}", id);
        notificationChannelRepository.deleteById(id);
    }
}
