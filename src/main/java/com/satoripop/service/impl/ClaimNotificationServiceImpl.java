package com.satoripop.service.impl;

import com.satoripop.domain.ClaimNotification;
import com.satoripop.repository.ClaimNotificationRepository;
import com.satoripop.service.ClaimNotificationService;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.service.mapper.ClaimNotificationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.ClaimNotification}.
 */
@Service
@Transactional
public class ClaimNotificationServiceImpl implements ClaimNotificationService {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimNotificationServiceImpl.class);

    private final ClaimNotificationRepository claimNotificationRepository;

    private final ClaimNotificationMapper claimNotificationMapper;

    public ClaimNotificationServiceImpl(
        ClaimNotificationRepository claimNotificationRepository,
        ClaimNotificationMapper claimNotificationMapper
    ) {
        this.claimNotificationRepository = claimNotificationRepository;
        this.claimNotificationMapper = claimNotificationMapper;
    }

    @Override
    public ClaimNotificationDTO save(ClaimNotificationDTO claimNotificationDTO) {
        LOG.debug("Request to save ClaimNotification : {}", claimNotificationDTO);
        ClaimNotification claimNotification = claimNotificationMapper.toEntity(claimNotificationDTO);
        claimNotification = claimNotificationRepository.save(claimNotification);
        return claimNotificationMapper.toDto(claimNotification);
    }

    @Override
    public ClaimNotificationDTO update(ClaimNotificationDTO claimNotificationDTO) {
        LOG.debug("Request to update ClaimNotification : {}", claimNotificationDTO);
        ClaimNotification claimNotification = claimNotificationMapper.toEntity(claimNotificationDTO);
        claimNotification = claimNotificationRepository.save(claimNotification);
        return claimNotificationMapper.toDto(claimNotification);
    }

    @Override
    public Optional<ClaimNotificationDTO> partialUpdate(ClaimNotificationDTO claimNotificationDTO) {
        LOG.debug("Request to partially update ClaimNotification : {}", claimNotificationDTO);

        return claimNotificationRepository
            .findById(claimNotificationDTO.getId())
            .map(existingClaimNotification -> {
                claimNotificationMapper.partialUpdate(existingClaimNotification, claimNotificationDTO);

                return existingClaimNotification;
            })
            .map(claimNotificationRepository::save)
            .map(claimNotificationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClaimNotificationDTO> findOne(Long id) {
        LOG.debug("Request to get ClaimNotification : {}", id);
        return claimNotificationRepository.findById(id).map(claimNotificationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ClaimNotification : {}", id);
        claimNotificationRepository.deleteById(id);
    }
}
