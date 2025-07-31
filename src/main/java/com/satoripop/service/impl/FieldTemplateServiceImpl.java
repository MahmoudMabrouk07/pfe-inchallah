package com.satoripop.service.impl;

import com.satoripop.domain.FieldTemplate;
import com.satoripop.repository.FieldTemplateRepository;
import com.satoripop.service.FieldTemplateService;
import com.satoripop.service.dto.FieldTemplateDTO;
import com.satoripop.service.mapper.FieldTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.FieldTemplate}.
 */
@Service
@Transactional
public class FieldTemplateServiceImpl implements FieldTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTemplateServiceImpl.class);

    private final FieldTemplateRepository fieldTemplateRepository;

    private final FieldTemplateMapper fieldTemplateMapper;

    public FieldTemplateServiceImpl(FieldTemplateRepository fieldTemplateRepository, FieldTemplateMapper fieldTemplateMapper) {
        this.fieldTemplateRepository = fieldTemplateRepository;
        this.fieldTemplateMapper = fieldTemplateMapper;
    }

    @Override
    public FieldTemplateDTO save(FieldTemplateDTO fieldTemplateDTO) {
        LOG.debug("Request to save FieldTemplate : {}", fieldTemplateDTO);
        FieldTemplate fieldTemplate = fieldTemplateMapper.toEntity(fieldTemplateDTO);
        fieldTemplate = fieldTemplateRepository.save(fieldTemplate);
        return fieldTemplateMapper.toDto(fieldTemplate);
    }

    @Override
    public FieldTemplateDTO update(FieldTemplateDTO fieldTemplateDTO) {
        LOG.debug("Request to update FieldTemplate : {}", fieldTemplateDTO);
        FieldTemplate fieldTemplate = fieldTemplateMapper.toEntity(fieldTemplateDTO);
        fieldTemplate = fieldTemplateRepository.save(fieldTemplate);
        return fieldTemplateMapper.toDto(fieldTemplate);
    }

    @Override
    public Optional<FieldTemplateDTO> partialUpdate(FieldTemplateDTO fieldTemplateDTO) {
        LOG.debug("Request to partially update FieldTemplate : {}", fieldTemplateDTO);

        return fieldTemplateRepository
            .findById(fieldTemplateDTO.getId())
            .map(existingFieldTemplate -> {
                fieldTemplateMapper.partialUpdate(existingFieldTemplate, fieldTemplateDTO);

                return existingFieldTemplate;
            })
            .map(fieldTemplateRepository::save)
            .map(fieldTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FieldTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get FieldTemplate : {}", id);
        return fieldTemplateRepository.findById(id).map(fieldTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FieldTemplate : {}", id);
        fieldTemplateRepository.deleteById(id);
    }
}
