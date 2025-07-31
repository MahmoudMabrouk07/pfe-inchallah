package com.satoripop.service.impl;

import com.satoripop.domain.Gate;
import com.satoripop.repository.GateRepository;
import com.satoripop.service.GateService;
import com.satoripop.service.dto.GateDTO;
import com.satoripop.service.mapper.GateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Gate}.
 */
@Service
@Transactional
public class GateServiceImpl implements GateService {

    private static final Logger LOG = LoggerFactory.getLogger(GateServiceImpl.class);

    private final GateRepository gateRepository;

    private final GateMapper gateMapper;

    public GateServiceImpl(GateRepository gateRepository, GateMapper gateMapper) {
        this.gateRepository = gateRepository;
        this.gateMapper = gateMapper;
    }

    @Override
    public GateDTO save(GateDTO gateDTO) {
        LOG.debug("Request to save Gate : {}", gateDTO);
        Gate gate = gateMapper.toEntity(gateDTO);
        gate = gateRepository.save(gate);
        return gateMapper.toDto(gate);
    }

    @Override
    public GateDTO update(GateDTO gateDTO) {
        LOG.debug("Request to update Gate : {}", gateDTO);
        Gate gate = gateMapper.toEntity(gateDTO);
        gate = gateRepository.save(gate);
        return gateMapper.toDto(gate);
    }

    @Override
    public Optional<GateDTO> partialUpdate(GateDTO gateDTO) {
        LOG.debug("Request to partially update Gate : {}", gateDTO);

        return gateRepository
            .findById(gateDTO.getId())
            .map(existingGate -> {
                gateMapper.partialUpdate(existingGate, gateDTO);

                return existingGate;
            })
            .map(gateRepository::save)
            .map(gateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GateDTO> findOne(Long id) {
        LOG.debug("Request to get Gate : {}", id);
        return gateRepository.findById(id).map(gateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Gate : {}", id);
        gateRepository.deleteById(id);
    }
}
