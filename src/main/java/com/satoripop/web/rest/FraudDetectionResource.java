package com.satoripop.web.rest;

import com.satoripop.repository.FraudDetectionRepository;
import com.satoripop.service.FraudDetectionQueryService;
import com.satoripop.service.FraudDetectionService;
import com.satoripop.service.criteria.FraudDetectionCriteria;
import com.satoripop.service.dto.FraudDetectionDTO;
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
 * REST controller for managing {@link com.satoripop.domain.FraudDetection}.
 */
@RestController
@RequestMapping("/api/fraud-detections")
public class FraudDetectionResource {

    private static final Logger LOG = LoggerFactory.getLogger(FraudDetectionResource.class);

    private static final String ENTITY_NAME = "fraudDetection";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FraudDetectionService fraudDetectionService;

    private final FraudDetectionRepository fraudDetectionRepository;

    private final FraudDetectionQueryService fraudDetectionQueryService;

    public FraudDetectionResource(
        FraudDetectionService fraudDetectionService,
        FraudDetectionRepository fraudDetectionRepository,
        FraudDetectionQueryService fraudDetectionQueryService
    ) {
        this.fraudDetectionService = fraudDetectionService;
        this.fraudDetectionRepository = fraudDetectionRepository;
        this.fraudDetectionQueryService = fraudDetectionQueryService;
    }

    /**
     * {@code POST  /fraud-detections} : Create a new fraudDetection.
     *
     * @param fraudDetectionDTO the fraudDetectionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fraudDetectionDTO, or with status {@code 400 (Bad Request)} if the fraudDetection has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FraudDetectionDTO> createFraudDetection(@Valid @RequestBody FraudDetectionDTO fraudDetectionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save FraudDetection : {}", fraudDetectionDTO);
        if (fraudDetectionDTO.getId() != null) {
            throw new BadRequestAlertException("A new fraudDetection cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fraudDetectionDTO = fraudDetectionService.save(fraudDetectionDTO);
        return ResponseEntity.created(new URI("/api/fraud-detections/" + fraudDetectionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fraudDetectionDTO.getId().toString()))
            .body(fraudDetectionDTO);
    }

    /**
     * {@code PUT  /fraud-detections/:id} : Updates an existing fraudDetection.
     *
     * @param id the id of the fraudDetectionDTO to save.
     * @param fraudDetectionDTO the fraudDetectionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fraudDetectionDTO,
     * or with status {@code 400 (Bad Request)} if the fraudDetectionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fraudDetectionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FraudDetectionDTO> updateFraudDetection(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FraudDetectionDTO fraudDetectionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FraudDetection : {}, {}", id, fraudDetectionDTO);
        if (fraudDetectionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fraudDetectionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fraudDetectionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fraudDetectionDTO = fraudDetectionService.update(fraudDetectionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fraudDetectionDTO.getId().toString()))
            .body(fraudDetectionDTO);
    }

    /**
     * {@code PATCH  /fraud-detections/:id} : Partial updates given fields of an existing fraudDetection, field will ignore if it is null
     *
     * @param id the id of the fraudDetectionDTO to save.
     * @param fraudDetectionDTO the fraudDetectionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fraudDetectionDTO,
     * or with status {@code 400 (Bad Request)} if the fraudDetectionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fraudDetectionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fraudDetectionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FraudDetectionDTO> partialUpdateFraudDetection(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FraudDetectionDTO fraudDetectionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update FraudDetection partially : {}, {}", id, fraudDetectionDTO);
        if (fraudDetectionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fraudDetectionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fraudDetectionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FraudDetectionDTO> result = fraudDetectionService.partialUpdate(fraudDetectionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fraudDetectionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /fraud-detections} : get all the fraudDetections.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of fraudDetections in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FraudDetectionDTO>> getAllFraudDetections(
        FraudDetectionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FraudDetections by criteria: {}", criteria);

        Page<FraudDetectionDTO> page = fraudDetectionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /fraud-detections/count} : count all the fraudDetections.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFraudDetections(FraudDetectionCriteria criteria) {
        LOG.debug("REST request to count FraudDetections by criteria: {}", criteria);
        return ResponseEntity.ok().body(fraudDetectionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /fraud-detections/:id} : get the "id" fraudDetection.
     *
     * @param id the id of the fraudDetectionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fraudDetectionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FraudDetectionDTO> getFraudDetection(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FraudDetection : {}", id);
        Optional<FraudDetectionDTO> fraudDetectionDTO = fraudDetectionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fraudDetectionDTO);
    }

    /**
     * {@code DELETE  /fraud-detections/:id} : delete the "id" fraudDetection.
     *
     * @param id the id of the fraudDetectionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFraudDetection(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FraudDetection : {}", id);
        fraudDetectionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
