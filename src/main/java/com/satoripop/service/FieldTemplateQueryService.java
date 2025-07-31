package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.FieldTemplate;
import com.satoripop.repository.FieldTemplateRepository;
import com.satoripop.service.criteria.FieldTemplateCriteria;
import com.satoripop.service.dto.FieldTemplateDTO;
import com.satoripop.service.mapper.FieldTemplateMapper;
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
 * Service for executing complex queries for {@link FieldTemplate} entities in the database.
 * The main input is a {@link FieldTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FieldTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FieldTemplateQueryService extends QueryService<FieldTemplate> {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTemplateQueryService.class);

    private final FieldTemplateRepository fieldTemplateRepository;

    private final FieldTemplateMapper fieldTemplateMapper;

    public FieldTemplateQueryService(FieldTemplateRepository fieldTemplateRepository, FieldTemplateMapper fieldTemplateMapper) {
        this.fieldTemplateRepository = fieldTemplateRepository;
        this.fieldTemplateMapper = fieldTemplateMapper;
    }

    /**
     * Return a {@link Page} of {@link FieldTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FieldTemplateDTO> findByCriteria(FieldTemplateCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<FieldTemplate> specification = createSpecification(criteria);
        return fieldTemplateRepository.findAll(specification, page).map(fieldTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FieldTemplateCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FieldTemplate> specification = createSpecification(criteria);
        return fieldTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link FieldTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FieldTemplate> createSpecification(FieldTemplateCriteria criteria) {
        Specification<FieldTemplate> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), FieldTemplate_.id),
                buildStringSpecification(criteria.getFieldName(), FieldTemplate_.fieldName),
                buildStringSpecification(criteria.getFieldType(), FieldTemplate_.fieldType),
                buildStringSpecification(criteria.getRegexValidation(), FieldTemplate_.regexValidation),
                buildSpecification(criteria.getClaimTemplateId(), root ->
                    root.join(FieldTemplate_.claimTemplate, JoinType.LEFT).get(ClaimTemplate_.id)
                )
            );
        }
        return specification;
    }
}
