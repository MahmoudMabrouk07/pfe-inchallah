package com.satoripop.service.impl;

import com.satoripop.domain.Agent;
import com.satoripop.domain.Organization;
import com.satoripop.repository.AgentRepository;
import com.satoripop.repository.OrganizationRepository;
import com.satoripop.service.AgentService;
import com.satoripop.service.dto.AgentDTO;
import com.satoripop.service.mapper.AgentMapper;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Agent}.
 */
@Service
@Transactional
public class AgentServiceImpl implements AgentService {

    private static final Logger LOG = LoggerFactory.getLogger(AgentServiceImpl.class);

    private final AgentRepository agentRepository;

    private final AgentMapper agentMapper;

    private final OrganizationRepository organizationRepository;

    public AgentServiceImpl(AgentRepository agentRepository, AgentMapper agentMapper, OrganizationRepository organizationRepository) {
        this.agentRepository = agentRepository;
        this.agentMapper = agentMapper;
        this.organizationRepository = organizationRepository;
    }

    @Override
    public AgentDTO save(AgentDTO agentDTO) {
        LOG.debug("Request to save Agent : {}", agentDTO);
        Agent agent = agentMapper.toEntity(agentDTO);
        agent = agentRepository.save(agent);
        return agentMapper.toDto(agent);
    }

    @Override
    public AgentDTO update(AgentDTO agentDTO) {
        LOG.debug("Request to update Agent : {}", agentDTO);
        Agent agent = agentMapper.toEntity(agentDTO);
        agent = agentRepository.save(agent);
        return agentMapper.toDto(agent);
    }

    @Override
    public Optional<AgentDTO> partialUpdate(AgentDTO agentDTO) {
        LOG.debug("Request to partially update Agent : {}", agentDTO);

        return agentRepository
            .findById(agentDTO.getId())
            .map(existingAgent -> {
                agentMapper.partialUpdate(existingAgent, agentDTO);

                return existingAgent;
            })
            .map(agentRepository::save)
            .map(agentMapper::toDto);
    }

    public Page<AgentDTO> findAllWithEagerRelationships(Pageable pageable) {
        return agentRepository.findAllWithEagerRelationships(pageable).map(agentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AgentDTO> findOne(Long id) {
        LOG.debug("Request to get Agent : {}", id);
        return agentRepository.findOneWithEagerRelationships(id).map(agentMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Agent : {}", id);
        agentRepository.deleteById(id);
    }

    @Override
    public AgentDTO createAndAssociateWithOrganization(AgentDTO agentDTO, Long organizationId) {
        LOG.debug("Request to create an Agent and associate it with Organization ID : {}", organizationId);

        Optional<Organization> organizationOptional = organizationRepository.findById(organizationId);
        if (organizationOptional.isEmpty()) {
            throw new EntityNotFoundException("Organization not found for ID " + organizationId);
        }

        Agent agent = agentMapper.toEntity(agentDTO);
        agent.setOrganization(organizationOptional.get());
        agent = agentRepository.save(agent);

        return agentMapper.toDto(agent);
    }
}
