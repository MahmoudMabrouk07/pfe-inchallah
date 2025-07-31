package com.satoripop.service;

import com.satoripop.domain.*; // for static metamodels
import com.satoripop.domain.Administrator;
import com.satoripop.repository.AdministratorRepository;
import com.satoripop.service.criteria.AdministratorCriteria;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.mapper.AdministratorMapper;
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
 * Service for executing complex queries for {@link Administrator} entities in the database.
 * The main input is a {@link AdministratorCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AdministratorDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AdministratorQueryService extends QueryService<Administrator> {

    private static final Logger LOG = LoggerFactory.getLogger(AdministratorQueryService.class);

    private final AdministratorRepository administratorRepository;

    private final AdministratorMapper administratorMapper;

    public AdministratorQueryService(AdministratorRepository administratorRepository, AdministratorMapper administratorMapper) {
        this.administratorRepository = administratorRepository;
        this.administratorMapper = administratorMapper;
    }

    /**
     * Return a {@link Page} of {@link AdministratorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AdministratorDTO> findByCriteria(AdministratorCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Administrator> specification = createSpecification(criteria);
        return administratorRepository.findAll(specification, page).map(administratorMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AdministratorCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Administrator> specification = createSpecification(criteria);
        return administratorRepository.count(specification);
    }

    /**
     * Function to convert {@link AdministratorCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Administrator> createSpecification(AdministratorCriteria criteria) {
        Specification<Administrator> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Administrator_.id),
                buildStringSpecification(criteria.getFirstName(), Administrator_.firstName),
                buildStringSpecification(criteria.getLastName(), Administrator_.lastName),
                buildStringSpecification(criteria.getEmail(), Administrator_.email),
                buildStringSpecification(criteria.getPassword(), Administrator_.password),
                buildStringSpecification(criteria.getPhoneNumber(), Administrator_.phoneNumber),
                buildStringSpecification(criteria.getDepartment(), Administrator_.department),
                buildSpecification(criteria.getUserId(), root -> root.join(Administrator_.user, JoinType.LEFT).get(User_.id)),
                buildSpecification(criteria.getClaimNotificationId(), root ->
                    root.join(Administrator_.claimNotifications, JoinType.LEFT).get(ClaimNotification_.id)
                ),
                buildSpecification(criteria.getOrganizationId(), root ->
                    root.join(Administrator_.organization, JoinType.LEFT).get(Organization_.id)
                ),
                buildSpecification(criteria.getClaimId(), root -> root.join(Administrator_.claims, JoinType.LEFT).get(Claim_.id))
            );
        }
        return specification;
    }
}
