package com.satoripop.service.impl;

import com.satoripop.domain.Claim;
import com.satoripop.domain.enumeration.ClaimStatus;
import com.satoripop.repository.AgentRepository;
import com.satoripop.repository.ClaimRepository;
import com.satoripop.service.ClaimService;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.mapper.ClaimMapper;
import java.time.Instant;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Claim}.
 */
@Service
@Transactional
public class ClaimServiceImpl implements ClaimService {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimServiceImpl.class);

    private final ClaimRepository claimRepository;

    private final ClaimMapper claimMapper;

    private final AgentRepository agentRepository;

    public ClaimServiceImpl(ClaimRepository claimRepository, ClaimMapper claimMapper, AgentRepository agentRepository) {
        this.claimRepository = claimRepository;
        this.claimMapper = claimMapper;
        this.agentRepository = agentRepository;
    }

    @Override
    public ClaimDTO save(ClaimDTO claimDTO) {
        LOG.debug("Request to save Claim : {}", claimDTO);
        if (claimDTO.getStatus() == null) {
            claimDTO.setStatus(ClaimStatus.NEW);
        }
        if (claimDTO.getSubmissionDate() == null) {
            claimDTO.setSubmissionDate(Instant.now());
        }
        // you need to add every single entity to the claim before persisting it

        Claim claim = claimMapper.toEntity(claimDTO);
        claim.setAgent(agentRepository.findByEmail(SecurityContextHolder.getContext().getAuthentication().getName()));
        claim = claimRepository.save(claim);
        return claimMapper.toDto(claim);
    }

    @Override
    public ClaimDTO update(ClaimDTO claimDTO) {
        LOG.debug("Request to update Claim : {}", claimDTO);
        Claim claim = claimMapper.toEntity(claimDTO);
        claim = claimRepository.save(claim);
        return claimMapper.toDto(claim);
    }

    @Override
    public Optional<ClaimDTO> partialUpdate(ClaimDTO claimDTO) {
        LOG.debug("Request to partially update Claim : {}", claimDTO);

        return claimRepository
            .findById(claimDTO.getId())
            .map(existingClaim -> {
                claimMapper.partialUpdate(existingClaim, claimDTO);

                return existingClaim;
            })
            .map(claimRepository::save)
            .map(claimMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClaimDTO> findOne(Long id) {
        LOG.debug("Request to get Claim : {}", id);
        return claimRepository.findById(id).map(claimMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Claim : {}", id);
        claimRepository.deleteById(id);
    }
}
