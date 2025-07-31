package com.satoripop.web.rest;

import com.satoripop.repository.GateRepository;
import com.satoripop.service.GateQueryService;
import com.satoripop.service.GateService;
import com.satoripop.service.criteria.GateCriteria;
import com.satoripop.service.dto.GateDTO;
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
 * REST controller for managing {@link com.satoripop.domain.Gate}.
 */
@RestController
@RequestMapping("/api/gates")
public class GateResource {

    private static final Logger LOG = LoggerFactory.getLogger(GateResource.class);

    private static final String ENTITY_NAME = "gate";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final GateService gateService;

    private final GateRepository gateRepository;

    private final GateQueryService gateQueryService;

    public GateResource(GateService gateService, GateRepository gateRepository, GateQueryService gateQueryService) {
        this.gateService = gateService;
        this.gateRepository = gateRepository;
        this.gateQueryService = gateQueryService;
    }

    /**
     * {@code POST  /gates} : Create a new gate.
     *
     * @param gateDTO the gateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new gateDTO, or with status {@code 400 (Bad Request)} if the gate has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<GateDTO> createGate(@Valid @RequestBody GateDTO gateDTO) throws URISyntaxException {
        LOG.debug("REST request to save Gate : {}", gateDTO);
        if (gateDTO.getId() != null) {
            throw new BadRequestAlertException("A new gate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        gateDTO = gateService.save(gateDTO);
        return ResponseEntity.created(new URI("/api/gates/" + gateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, gateDTO.getId().toString()))
            .body(gateDTO);
    }

    /**
     * {@code PUT  /gates/:id} : Updates an existing gate.
     *
     * @param id the id of the gateDTO to save.
     * @param gateDTO the gateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated gateDTO,
     * or with status {@code 400 (Bad Request)} if the gateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the gateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GateDTO> updateGate(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody GateDTO gateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Gate : {}, {}", id, gateDTO);
        if (gateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, gateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!gateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        gateDTO = gateService.update(gateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, gateDTO.getId().toString()))
            .body(gateDTO);
    }

    /**
     * {@code PATCH  /gates/:id} : Partial updates given fields of an existing gate, field will ignore if it is null
     *
     * @param id the id of the gateDTO to save.
     * @param gateDTO the gateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated gateDTO,
     * or with status {@code 400 (Bad Request)} if the gateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the gateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the gateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<GateDTO> partialUpdateGate(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody GateDTO gateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Gate partially : {}, {}", id, gateDTO);
        if (gateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, gateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!gateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<GateDTO> result = gateService.partialUpdate(gateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, gateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /gates} : get all the gates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of gates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<GateDTO>> getAllGates(
        GateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Gates by criteria: {}", criteria);

        Page<GateDTO> page = gateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /gates/count} : count all the gates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countGates(GateCriteria criteria) {
        LOG.debug("REST request to count Gates by criteria: {}", criteria);
        return ResponseEntity.ok().body(gateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /gates/:id} : get the "id" gate.
     *
     * @param id the id of the gateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the gateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GateDTO> getGate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Gate : {}", id);
        Optional<GateDTO> gateDTO = gateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(gateDTO);
    }

    /**
     * {@code DELETE  /gates/:id} : delete the "id" gate.
     *
     * @param id the id of the gateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Gate : {}", id);
        gateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
