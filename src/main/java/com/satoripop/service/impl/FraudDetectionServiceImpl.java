package com.satoripop.service.impl;

import com.satoripop.domain.FraudDetection;
import com.satoripop.repository.FraudDetectionRepository;
import com.satoripop.service.FraudDetectionService;
import com.satoripop.service.dto.FraudDetectionDTO;
import com.satoripop.service.mapper.FraudDetectionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.FraudDetection}.
 */
@Service
@Transactional
public class FraudDetectionServiceImpl implements FraudDetectionService {

    private static final Logger LOG = LoggerFactory.getLogger(FraudDetectionServiceImpl.class);

    private final FraudDetectionRepository fraudDetectionRepository;

    private final FraudDetectionMapper fraudDetectionMapper;

    public FraudDetectionServiceImpl(FraudDetectionRepository fraudDetectionRepository, FraudDetectionMapper fraudDetectionMapper) {
        this.fraudDetectionRepository = fraudDetectionRepository;
        this.fraudDetectionMapper = fraudDetectionMapper;
    }

    @Override
    public FraudDetectionDTO save(FraudDetectionDTO fraudDetectionDTO) {
        LOG.debug("Request to save FraudDetection : {}", fraudDetectionDTO);
        FraudDetection fraudDetection = fraudDetectionMapper.toEntity(fraudDetectionDTO);
        fraudDetection = fraudDetectionRepository.save(fraudDetection);
        return fraudDetectionMapper.toDto(fraudDetection);
    }

    @Override
    public FraudDetectionDTO update(FraudDetectionDTO fraudDetectionDTO) {
        LOG.debug("Request to update FraudDetection : {}", fraudDetectionDTO);
        FraudDetection fraudDetection = fraudDetectionMapper.toEntity(fraudDetectionDTO);
        fraudDetection = fraudDetectionRepository.save(fraudDetection);
        return fraudDetectionMapper.toDto(fraudDetection);
    }

    @Override
    public Optional<FraudDetectionDTO> partialUpdate(FraudDetectionDTO fraudDetectionDTO) {
        LOG.debug("Request to partially update FraudDetection : {}", fraudDetectionDTO);

        return fraudDetectionRepository
            .findById(fraudDetectionDTO.getId())
            .map(existingFraudDetection -> {
                fraudDetectionMapper.partialUpdate(existingFraudDetection, fraudDetectionDTO);

                return existingFraudDetection;
            })
            .map(fraudDetectionRepository::save)
            .map(fraudDetectionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FraudDetectionDTO> findOne(Long id) {
        LOG.debug("Request to get FraudDetection : {}", id);
        return fraudDetectionRepository.findById(id).map(fraudDetectionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FraudDetection : {}", id);
        fraudDetectionRepository.deleteById(id);
    }
}
