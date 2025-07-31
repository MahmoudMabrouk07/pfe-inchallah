package com.satoripop.service.impl;

import com.satoripop.domain.ModelAI;
import com.satoripop.repository.ModelAIRepository;
import com.satoripop.service.ModelAIService;
import com.satoripop.service.dto.ModelAIDTO;
import com.satoripop.service.mapper.ModelAIMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.ModelAI}.
 */
@Service
@Transactional
public class ModelAIServiceImpl implements ModelAIService {

    private static final Logger LOG = LoggerFactory.getLogger(ModelAIServiceImpl.class);

    private final ModelAIRepository modelAIRepository;

    private final ModelAIMapper modelAIMapper;

    public ModelAIServiceImpl(ModelAIRepository modelAIRepository, ModelAIMapper modelAIMapper) {
        this.modelAIRepository = modelAIRepository;
        this.modelAIMapper = modelAIMapper;
    }

    @Override
    public ModelAIDTO save(ModelAIDTO modelAIDTO) {
        LOG.debug("Request to save ModelAI : {}", modelAIDTO);
        ModelAI modelAI = modelAIMapper.toEntity(modelAIDTO);
        modelAI = modelAIRepository.save(modelAI);
        return modelAIMapper.toDto(modelAI);
    }

    @Override
    public ModelAIDTO update(ModelAIDTO modelAIDTO) {
        LOG.debug("Request to update ModelAI : {}", modelAIDTO);
        ModelAI modelAI = modelAIMapper.toEntity(modelAIDTO);
        modelAI = modelAIRepository.save(modelAI);
        return modelAIMapper.toDto(modelAI);
    }

    @Override
    public Optional<ModelAIDTO> partialUpdate(ModelAIDTO modelAIDTO) {
        LOG.debug("Request to partially update ModelAI : {}", modelAIDTO);

        return modelAIRepository
            .findById(modelAIDTO.getId())
            .map(existingModelAI -> {
                modelAIMapper.partialUpdate(existingModelAI, modelAIDTO);

                return existingModelAI;
            })
            .map(modelAIRepository::save)
            .map(modelAIMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ModelAIDTO> findOne(Long id) {
        LOG.debug("Request to get ModelAI : {}", id);
        return modelAIRepository.findById(id).map(modelAIMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ModelAI : {}", id);
        modelAIRepository.deleteById(id);
    }
}
