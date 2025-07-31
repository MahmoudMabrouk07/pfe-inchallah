package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.FraudDetection;
import com.satoripop.repository.FraudDetectionRepository;
import com.satoripop.service.criteria.FraudDetectionCriteria;
import com.satoripop.service.dto.FraudDetectionDTO;
import com.satoripop.service.mapper.FraudDetectionMapper;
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
 * Service for executing complex queries for {@link FraudDetection} entities in the database.
 * The main input is a {@link FraudDetectionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FraudDetectionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FraudDetectionQueryService extends QueryService<FraudDetection> {

    private static final Logger LOG = LoggerFactory.getLogger(FraudDetectionQueryService.class);

    private final FraudDetectionRepository fraudDetectionRepository;

    private final FraudDetectionMapper fraudDetectionMapper;

    public FraudDetectionQueryService(FraudDetectionRepository fraudDetectionRepository, FraudDetectionMapper fraudDetectionMapper) {
        this.fraudDetectionRepository = fraudDetectionRepository;
        this.fraudDetectionMapper = fraudDetectionMapper;
    }

    /**
     * Return a {@link Page} of {@link FraudDetectionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FraudDetectionDTO> findByCriteria(FraudDetectionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FraudDetection> specification = createSpecification(criteria);
        return fraudDetectionRepository.findAll(specification, page).map(fraudDetectionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FraudDetectionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FraudDetection> specification = createSpecification(criteria);
        return fraudDetectionRepository.count(specification);
    }

    /**
     * Function to convert {@link FraudDetectionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FraudDetection> createSpecification(FraudDetectionCriteria criteria) {
        Specification<FraudDetection> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), FraudDetection_.id),
                buildRangeSpecification(criteria.getModel(), FraudDetection_.model),
                buildRangeSpecification(criteria.getScore(), FraudDetection_.score),
                buildRangeSpecification(criteria.getDetectionDate(), FraudDetection_.detectionDate),
                buildStringSpecification(criteria.getRiskLevel(), FraudDetection_.riskLevel),
                buildStringSpecification(criteria.getDetails(), FraudDetection_.details),
                buildSpecification(criteria.getModelAIId(), root -> root.join(FraudDetection_.modelAI, JoinType.LEFT).get(ModelAI_.id))
            );
        }
        return specification;
    }
}
