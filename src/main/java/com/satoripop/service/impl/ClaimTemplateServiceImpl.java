package com.satoripop.service.impl;

import com.satoripop.domain.ClaimTemplate;
import com.satoripop.repository.ClaimTemplateRepository;
import com.satoripop.service.ClaimTemplateService;
import com.satoripop.service.dto.ClaimTemplateDTO;
import com.satoripop.service.mapper.ClaimTemplateMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.ClaimTemplate}.
 */
@Service
@Transactional
public class ClaimTemplateServiceImpl implements ClaimTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimTemplateServiceImpl.class);

    private final ClaimTemplateRepository claimTemplateRepository;

    private final ClaimTemplateMapper claimTemplateMapper;

    public ClaimTemplateServiceImpl(ClaimTemplateRepository claimTemplateRepository, ClaimTemplateMapper claimTemplateMapper) {
        this.claimTemplateRepository = claimTemplateRepository;
        this.claimTemplateMapper = claimTemplateMapper;
    }

    @Override
    public ClaimTemplateDTO save(ClaimTemplateDTO claimTemplateDTO) {
        LOG.debug("Request to save ClaimTemplate : {}", claimTemplateDTO);
        ClaimTemplate claimTemplate = claimTemplateMapper.toEntity(claimTemplateDTO);
        claimTemplate = claimTemplateRepository.save(claimTemplate);
        return claimTemplateMapper.toDto(claimTemplate);
    }

    @Override
    public ClaimTemplateDTO update(ClaimTemplateDTO claimTemplateDTO) {
        LOG.debug("Request to update ClaimTemplate : {}", claimTemplateDTO);
        ClaimTemplate claimTemplate = claimTemplateMapper.toEntity(claimTemplateDTO);
        claimTemplate = claimTemplateRepository.save(claimTemplate);
        return claimTemplateMapper.toDto(claimTemplate);
    }

    @Override
    public Optional<ClaimTemplateDTO> partialUpdate(ClaimTemplateDTO claimTemplateDTO) {
        LOG.debug("Request to partially update ClaimTemplate : {}", claimTemplateDTO);

        return claimTemplateRepository
            .findById(claimTemplateDTO.getId())
            .map(existingClaimTemplate -> {
                claimTemplateMapper.partialUpdate(existingClaimTemplate, claimTemplateDTO);

                return existingClaimTemplate;
            })
            .map(claimTemplateRepository::save)
            .map(claimTemplateMapper::toDto);
    }

    /**
     *  Get all the claimTemplates where Claim is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<ClaimTemplateDTO> findAllWhereClaimIsNull() {
        LOG.debug("Request to get all claimTemplates where Claim is null");
        return StreamSupport.stream(claimTemplateRepository.findAll().spliterator(), false)
            .filter(claimTemplate -> claimTemplate.getClaim() == null)
            .map(claimTemplateMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClaimTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get ClaimTemplate : {}", id);
        return claimTemplateRepository.findById(id).map(claimTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ClaimTemplate : {}", id);
        claimTemplateRepository.deleteById(id);
    }
}
