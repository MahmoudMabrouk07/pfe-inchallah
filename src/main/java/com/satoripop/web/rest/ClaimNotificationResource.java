package com.satoripop.web.rest;

import com.satoripop.repository.ClaimNotificationRepository;
import com.satoripop.service.ClaimNotificationQueryService;
import com.satoripop.service.ClaimNotificationService;
import com.satoripop.service.criteria.ClaimNotificationCriteria;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.satoripop.domain.ClaimNotification}.
 */
@RestController
@RequestMapping("/api/claim-notifications")
public class ClaimNotificationResource {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimNotificationResource.class);

    private static final String ENTITY_NAME = "claimNotification";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ClaimNotificationService claimNotificationService;

    private final ClaimNotificationRepository claimNotificationRepository;

    private final ClaimNotificationQueryService claimNotificationQueryService;

    public ClaimNotificationResource(
        ClaimNotificationService claimNotificationService,
        ClaimNotificationRepository claimNotificationRepository,
        ClaimNotificationQueryService claimNotificationQueryService
    ) {
        this.claimNotificationService = claimNotificationService;
        this.claimNotificationRepository = claimNotificationRepository;
        this.claimNotificationQueryService = claimNotificationQueryService;
    }

    /**
     * {@code POST  /claim-notifications} : Create a new claimNotification.
     *
     * @param claimNotificationDTO the claimNotificationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new claimNotificationDTO, or with status {@code 400 (Bad Request)} if the claimNotification has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ClaimNotificationDTO> createClaimNotification(@Valid @RequestBody ClaimNotificationDTO claimNotificationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ClaimNotification : {}", claimNotificationDTO);
        if (claimNotificationDTO.getId() != null) {
            throw new BadRequestAlertException("A new claimNotification cannot already have an ID", ENTITY_NAME, "idexists");
        }
        claimNotificationDTO = claimNotificationService.save(claimNotificationDTO);
        return ResponseEntity.created(new URI("/api/claim-notifications/" + claimNotificationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, claimNotificationDTO.getId().toString()))
            .body(claimNotificationDTO);
    }

    /**
     * {@code PUT  /claim-notifications/:id} : Updates an existing claimNotification.
     *
     * @param id the id of the claimNotificationDTO to save.
     * @param claimNotificationDTO the claimNotificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated claimNotificationDTO,
     * or with status {@code 400 (Bad Request)} if the claimNotificationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the claimNotificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClaimNotificationDTO> updateClaimNotification(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ClaimNotificationDTO claimNotificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ClaimNotification : {}, {}", id, claimNotificationDTO);
        if (claimNotificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, claimNotificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!claimNotificationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        claimNotificationDTO = claimNotificationService.update(claimNotificationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, claimNotificationDTO.getId().toString()))
            .body(claimNotificationDTO);
    }

    /**
     * {@code PATCH  /claim-notifications/:id} : Partial updates given fields of an existing claimNotification, field will ignore if it is null
     *
     * @param id the id of the claimNotificationDTO to save.
     * @param claimNotificationDTO the claimNotificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated claimNotificationDTO,
     * or with status {@code 400 (Bad Request)} if the claimNotificationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the claimNotificationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the claimNotificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ClaimNotificationDTO> partialUpdateClaimNotification(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ClaimNotificationDTO claimNotificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ClaimNotification partially : {}, {}", id, claimNotificationDTO);
        if (claimNotificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, claimNotificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!claimNotificationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ClaimNotificationDTO> result = claimNotificationService.partialUpdate(claimNotificationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, claimNotificationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /claim-notifications} : get all the claimNotifications.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of claimNotifications in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ClaimNotificationDTO>> getAllClaimNotifications(
        ClaimNotificationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ClaimNotifications by criteria: {}", criteria);

        Page<ClaimNotificationDTO> page = claimNotificationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /claim-notifications/count} : count all the claimNotifications.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countClaimNotifications(ClaimNotificationCriteria criteria) {
        LOG.debug("REST request to count ClaimNotifications by criteria: {}", criteria);
        return ResponseEntity.ok().body(claimNotificationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /claim-notifications/:id} : get the "id" claimNotification.
     *
     * @param id the id of the claimNotificationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the claimNotificationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClaimNotificationDTO> getClaimNotification(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ClaimNotification : {}", id);
        Optional<ClaimNotificationDTO> claimNotificationDTO = claimNotificationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(claimNotificationDTO);
    }

    /**
     * {@code DELETE  /claim-notifications/:id} : delete the "id" claimNotification.
     *
     * @param id the id of the claimNotificationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClaimNotification(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ClaimNotification : {}", id);
        claimNotificationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
