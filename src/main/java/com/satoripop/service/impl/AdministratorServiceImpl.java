package com.satoripop.service.impl;

import com.satoripop.domain.Administrator;
import com.satoripop.repository.AdministratorRepository;
import com.satoripop.service.AdministratorService;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.mapper.AdministratorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Administrator}.
 */
@Service
@Transactional
public class AdministratorServiceImpl implements AdministratorService {

    private static final Logger LOG = LoggerFactory.getLogger(AdministratorServiceImpl.class);

    private final AdministratorRepository administratorRepository;

    private final AdministratorMapper administratorMapper;

    public AdministratorServiceImpl(AdministratorRepository administratorRepository, AdministratorMapper administratorMapper) {
        this.administratorRepository = administratorRepository;
        this.administratorMapper = administratorMapper;
    }

    @Override
    public AdministratorDTO save(AdministratorDTO administratorDTO) {
        LOG.debug("Request to save Administrator : {}", administratorDTO);
        Administrator administrator = administratorMapper.toEntity(administratorDTO);
        administrator = administratorRepository.save(administrator);
        return administratorMapper.toDto(administrator);
    }

    @Override
    public AdministratorDTO update(AdministratorDTO administratorDTO) {
        LOG.debug("Request to update Administrator : {}", administratorDTO);
        Administrator administrator = administratorMapper.toEntity(administratorDTO);
        administrator = administratorRepository.save(administrator);
        return administratorMapper.toDto(administrator);
    }

    @Override
    public Optional<AdministratorDTO> partialUpdate(AdministratorDTO administratorDTO) {
        LOG.debug("Request to partially update Administrator : {}", administratorDTO);

        return administratorRepository
            .findById(administratorDTO.getId())
            .map(existingAdministrator -> {
                administratorMapper.partialUpdate(existingAdministrator, administratorDTO);

                return existingAdministrator;
            })
            .map(administratorRepository::save)
            .map(administratorMapper::toDto);
    }

    public Page<AdministratorDTO> findAllWithEagerRelationships(Pageable pageable) {
        return administratorRepository.findAllWithEagerRelationships(pageable).map(administratorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AdministratorDTO> findOne(Long id) {
        LOG.debug("Request to get Administrator : {}", id);
        return administratorRepository.findOneWithEagerRelationships(id).map(administratorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Administrator : {}", id);
        administratorRepository.deleteById(id);
    }
}
