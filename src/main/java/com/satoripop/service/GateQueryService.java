package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.Gate;
import com.satoripop.repository.GateRepository;
import com.satoripop.service.criteria.GateCriteria;
import com.satoripop.service.dto.GateDTO;
import com.satoripop.service.mapper.GateMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Gate} entities in the database.
 * The main input is a {@link GateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link GateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class GateQueryService extends QueryService<Gate> {

    private static final Logger LOG = LoggerFactory.getLogger(GateQueryService.class);

    private final GateRepository gateRepository;

    private final GateMapper gateMapper;

    public GateQueryService(GateRepository gateRepository, GateMapper gateMapper) {
        this.gateRepository = gateRepository;
        this.gateMapper = gateMapper;
    }

    /**
     * Return a {@link Page} of {@link GateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<GateDTO> findByCriteria(GateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Gate> specification = createSpecification(criteria);
        return gateRepository.findAll(specification, page).map(gateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(GateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Gate> specification = createSpecification(criteria);
        return gateRepository.count(specification);
    }

    /**
     * Function to convert {@link GateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Gate> createSpecification(GateCriteria criteria) {
        Specification<Gate> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Gate_.id),
                buildStringSpecification(criteria.getCondition(), Gate_.condition),
                buildStringSpecification(criteria.getActionSiVrai(), Gate_.actionSiVrai),
                buildStringSpecification(criteria.getActionSiFaux(), Gate_.actionSiFaux),
                buildSpecification(criteria.getWorkflowInstanceId(), root ->
                    root.join(Gate_.workflowInstance, JoinType.LEFT).get(WorkflowInstance_.id)
                )
            );
        }
        return specification;
    }
}
