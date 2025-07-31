package com.satoripop.web.rest;

import com.satoripop.repository.ClaimTemplateRepository;
import com.satoripop.service.ClaimTemplateQueryService;
import com.satoripop.service.ClaimTemplateService;
import com.satoripop.service.criteria.ClaimTemplateCriteria;
import com.satoripop.service.dto.ClaimTemplateDTO;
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
 * REST controller for managing {@link com.satoripop.domain.ClaimTemplate}.
 */
@RestController
@RequestMapping("/api/claim-templates")
public class ClaimTemplateResource {

    private static final Logger LOG = LoggerFactory.getLogger(ClaimTemplateResource.class);

    private static final String ENTITY_NAME = "claimTemplate";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ClaimTemplateService claimTemplateService;

    private final ClaimTemplateRepository claimTemplateRepository;

    private final ClaimTemplateQueryService claimTemplateQueryService;

    public ClaimTemplateResource(
        ClaimTemplateService claimTemplateService,
        ClaimTemplateRepository claimTemplateRepository,
        ClaimTemplateQueryService claimTemplateQueryService
    ) {
        this.claimTemplateService = claimTemplateService;
        this.claimTemplateRepository = claimTemplateRepository;
        this.claimTemplateQueryService = claimTemplateQueryService;
    }

    /**
     * {@code POST  /claim-templates} : Create a new claimTemplate.
     *
     * @param claimTemplateDTO the claimTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new claimTemplateDTO, or with status {@code 400 (Bad Request)} if the claimTemplate has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ClaimTemplateDTO> createClaimTemplate(@Valid @RequestBody ClaimTemplateDTO claimTemplateDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ClaimTemplate : {}", claimTemplateDTO);
        if (claimTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new claimTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        claimTemplateDTO = claimTemplateService.save(claimTemplateDTO);
        return ResponseEntity.created(new URI("/api/claim-templates/" + claimTemplateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, claimTemplateDTO.getId().toString()))
            .body(claimTemplateDTO);
    }

    /**
     * {@code PUT  /claim-templates/:id} : Updates an existing claimTemplate.
     *
     * @param id the id of the claimTemplateDTO to save.
     * @param claimTemplateDTO the claimTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated claimTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the claimTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the claimTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClaimTemplateDTO> updateClaimTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ClaimTemplateDTO claimTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ClaimTemplate : {}, {}", id, claimTemplateDTO);
        if (claimTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, claimTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!claimTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        claimTemplateDTO = claimTemplateService.update(claimTemplateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, claimTemplateDTO.getId().toString()))
            .body(claimTemplateDTO);
    }

    /**
     * {@code PATCH  /claim-templates/:id} : Partial updates given fields of an existing claimTemplate, field will ignore if it is null
     *
     * @param id the id of the claimTemplateDTO to save.
     * @param claimTemplateDTO the claimTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated claimTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the claimTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the claimTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the claimTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ClaimTemplateDTO> partialUpdateClaimTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ClaimTemplateDTO claimTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ClaimTemplate partially : {}, {}", id, claimTemplateDTO);
        if (claimTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, claimTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!claimTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ClaimTemplateDTO> result = claimTemplateService.partialUpdate(claimTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, claimTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /claim-templates} : get all the claimTemplates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of claimTemplates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ClaimTemplateDTO>> getAllClaimTemplates(
        ClaimTemplateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ClaimTemplates by criteria: {}", criteria);

        Page<ClaimTemplateDTO> page = claimTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /claim-templates/count} : count all the claimTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countClaimTemplates(ClaimTemplateCriteria criteria) {
        LOG.debug("REST request to count ClaimTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(claimTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /claim-templates/:id} : get the "id" claimTemplate.
     *
     * @param id the id of the claimTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the claimTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClaimTemplateDTO> getClaimTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ClaimTemplate : {}", id);
        Optional<ClaimTemplateDTO> claimTemplateDTO = claimTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(claimTemplateDTO);
    }

    /**
     * {@code DELETE  /claim-templates/:id} : delete the "id" claimTemplate.
     *
     * @param id the id of the claimTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClaimTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ClaimTemplate : {}", id);
        claimTemplateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
