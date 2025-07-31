package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.ModelAI;
import com.satoripop.repository.ModelAIRepository;
import com.satoripop.service.criteria.ModelAICriteria;
import com.satoripop.service.dto.ModelAIDTO;
import com.satoripop.service.mapper.ModelAIMapper;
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
 * Service for executing complex queries for {@link ModelAI} entities in the database.
 * The main input is a {@link ModelAICriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ModelAIDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ModelAIQueryService extends QueryService<ModelAI> {

    private static final Logger LOG = LoggerFactory.getLogger(ModelAIQueryService.class);

    private final ModelAIRepository modelAIRepository;

    private final ModelAIMapper modelAIMapper;

    public ModelAIQueryService(ModelAIRepository modelAIRepository, ModelAIMapper modelAIMapper) {
        this.modelAIRepository = modelAIRepository;
        this.modelAIMapper = modelAIMapper;
    }

    /**
     * Return a {@link Page} of {@link ModelAIDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ModelAIDTO> findByCriteria(ModelAICriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ModelAI> specification = createSpecification(criteria);
        return modelAIRepository.findAll(specification, page).map(modelAIMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ModelAICriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ModelAI> specification = createSpecification(criteria);
        return modelAIRepository.count(specification);
    }

    /**
     * Function to convert {@link ModelAICriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ModelAI> createSpecification(ModelAICriteria criteria) {
        Specification<ModelAI> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), ModelAI_.id),
                buildRangeSpecification(criteria.getFraudScore(), ModelAI_.fraudScore),
                buildStringSpecification(criteria.getClassification(), ModelAI_.classification),
                buildSpecification(criteria.getFraudDetectionId(), root ->
                    root.join(ModelAI_.fraudDetections, JoinType.LEFT).get(FraudDetection_.id)
                ),
                buildSpecification(criteria.getClaimId(), root -> root.join(ModelAI_.claims, JoinType.LEFT).get(Claim_.id))
            );
        }
        return specification;
    }
}
