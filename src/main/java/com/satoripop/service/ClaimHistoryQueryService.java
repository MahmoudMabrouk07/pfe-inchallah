package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.ClaimHistory;
import com.satoripop.repository.ClaimHistoryRepository;
import com.satoripop.service.criteria.ClaimHistoryCriteria;
import com.satoripop.service.dto.ClaimHistoryDTO;
import com.satoripop.service.mapper.ClaimHistoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ClaimHistory} entities in the database.
 * The main input is a {@link ClaimHistoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ClaimHistoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ClaimHistoryQueryService extends QueryService<ClaimHistory> {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimHistoryQueryService.class);

    private final ClaimHistoryRepository claimHistoryRepository;

    private final ClaimHistoryMapper claimHistoryMapper;

    public ClaimHistoryQueryService(ClaimHistoryRepository claimHistoryRepository, ClaimHistoryMapper claimHistoryMapper) {
        this.claimHistoryRepository = claimHistoryRepository;
        this.claimHistoryMapper = claimHistoryMapper;
    }

    /**
     * Return a {@link Page} of {@link ClaimHistoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ClaimHistoryDTO> findByCriteria(ClaimHistoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ClaimHistory> specification = createSpecification(criteria);
        return claimHistoryRepository.findAll(specification, page).map(claimHistoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ClaimHistoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ClaimHistory> specification = createSpecification(criteria);
        return claimHistoryRepository.count(specification);
    }

    /**
     * Function to convert {@link ClaimHistoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ClaimHistory> createSpecification(ClaimHistoryCriteria criteria) {
        Specification<ClaimHistory> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), ClaimHistory_.id),
                buildRangeSpecification(criteria.getModificationDate(), ClaimHistory_.modificationDate),
                buildSpecification(criteria.getOldStatus(), ClaimHistory_.oldStatus),
                buildSpecification(criteria.getNewStatus(), ClaimHistory_.newStatus),
                buildStringSpecification(criteria.getComment(), ClaimHistory_.comment)
            );
        }
        return specification;
    }
}
