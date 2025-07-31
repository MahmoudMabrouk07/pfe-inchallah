package com.satoripop.service.impl;

import com.satoripop.domain.ClaimHistory;
import com.satoripop.repository.ClaimHistoryRepository;
import com.satoripop.service.ClaimHistoryService;
import com.satoripop.service.dto.ClaimHistoryDTO;
import com.satoripop.service.mapper.ClaimHistoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.ClaimHistory}.
 */
@Service
@Transactional
public class ClaimHistoryServiceImpl implements ClaimHistoryService {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimHistoryServiceImpl.class);

    private final ClaimHistoryRepository claimHistoryRepository;

    private final ClaimHistoryMapper claimHistoryMapper;

    public ClaimHistoryServiceImpl(ClaimHistoryRepository claimHistoryRepository, ClaimHistoryMapper claimHistoryMapper) {
        this.claimHistoryRepository = claimHistoryRepository;
        this.claimHistoryMapper = claimHistoryMapper;
    }

    @Override
    public ClaimHistoryDTO save(ClaimHistoryDTO claimHistoryDTO) {
        LOG.debug("Request to save ClaimHistory : {}", claimHistoryDTO);
        ClaimHistory claimHistory = claimHistoryMapper.toEntity(claimHistoryDTO);
        claimHistory = claimHistoryRepository.save(claimHistory);
        return claimHistoryMapper.toDto(claimHistory);
    }

    @Override
    public ClaimHistoryDTO update(ClaimHistoryDTO claimHistoryDTO) {
        LOG.debug("Request to update ClaimHistory : {}", claimHistoryDTO);
        ClaimHistory claimHistory = claimHistoryMapper.toEntity(claimHistoryDTO);
        claimHistory = claimHistoryRepository.save(claimHistory);
        return claimHistoryMapper.toDto(claimHistory);
    }

    @Override
    public Optional<ClaimHistoryDTO> partialUpdate(ClaimHistoryDTO claimHistoryDTO) {
        LOG.debug("Request to partially update ClaimHistory : {}", claimHistoryDTO);

        return claimHistoryRepository
            .findById(claimHistoryDTO.getId())
            .map(existingClaimHistory -> {
                claimHistoryMapper.partialUpdate(existingClaimHistory, claimHistoryDTO);

                return existingClaimHistory;
            })
            .map(claimHistoryRepository::save)
            .map(claimHistoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClaimHistoryDTO> findOne(Long id) {
        LOG.debug("Request to get ClaimHistory : {}", id);
        return claimHistoryRepository.findById(id).map(claimHistoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ClaimHistory : {}", id);
        claimHistoryRepository.deleteById(id);
    }
}
