package com.satoripop.web.rest;

import com.satoripop.repository.ModelAIRepository;
import com.satoripop.service.ModelAIQueryService;
import com.satoripop.service.ModelAIService;
import com.satoripop.service.criteria.ModelAICriteria;
import com.satoripop.service.dto.ModelAIDTO;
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
 * REST controller for managing {@link com.satoripop.domain.ModelAI}.
 */
@RestController
@RequestMapping("/api/model-ais")
public class ModelAIResource {

    private static final Logger LOG = LoggerFactory.getLogger(ModelAIResource.class);

    private static final String ENTITY_NAME = "modelAI";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ModelAIService modelAIService;

    private final ModelAIRepository modelAIRepository;

    private final ModelAIQueryService modelAIQueryService;

    public ModelAIResource(ModelAIService modelAIService, ModelAIRepository modelAIRepository, ModelAIQueryService modelAIQueryService) {
        this.modelAIService = modelAIService;
        this.modelAIRepository = modelAIRepository;
        this.modelAIQueryService = modelAIQueryService;
    }

    /**
     * {@code POST  /model-ais} : Create a new modelAI.
     *
     * @param modelAIDTO the modelAIDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new modelAIDTO, or with status {@code 400 (Bad Request)} if the modelAI has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ModelAIDTO> createModelAI(@Valid @RequestBody ModelAIDTO modelAIDTO) throws URISyntaxException {
        LOG.debug("REST request to save ModelAI : {}", modelAIDTO);
        if (modelAIDTO.getId() != null) {
            throw new BadRequestAlertException("A new modelAI cannot already have an ID", ENTITY_NAME, "idexists");
        }
        modelAIDTO = modelAIService.save(modelAIDTO);
        return ResponseEntity.created(new URI("/api/model-ais/" + modelAIDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, modelAIDTO.getId().toString()))
            .body(modelAIDTO);
    }

    /**
     * {@code PUT  /model-ais/:id} : Updates an existing modelAI.
     *
     * @param id the id of the modelAIDTO to save.
     * @param modelAIDTO the modelAIDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modelAIDTO,
     * or with status {@code 400 (Bad Request)} if the modelAIDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the modelAIDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ModelAIDTO> updateModelAI(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ModelAIDTO modelAIDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ModelAI : {}, {}", id, modelAIDTO);
        if (modelAIDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modelAIDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!modelAIRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        modelAIDTO = modelAIService.update(modelAIDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, modelAIDTO.getId().toString()))
            .body(modelAIDTO);
    }

    /**
     * {@code PATCH  /model-ais/:id} : Partial updates given fields of an existing modelAI, field will ignore if it is null
     *
     * @param id the id of the modelAIDTO to save.
     * @param modelAIDTO the modelAIDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modelAIDTO,
     * or with status {@code 400 (Bad Request)} if the modelAIDTO is not valid,
     * or with status {@code 404 (Not Found)} if the modelAIDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the modelAIDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ModelAIDTO> partialUpdateModelAI(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ModelAIDTO modelAIDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ModelAI partially : {}, {}", id, modelAIDTO);
        if (modelAIDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modelAIDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!modelAIRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ModelAIDTO> result = modelAIService.partialUpdate(modelAIDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, modelAIDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /model-ais} : get all the modelAIS.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of modelAIS in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ModelAIDTO>> getAllModelAIS(
        ModelAICriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ModelAIS by criteria: {}", criteria);

        Page<ModelAIDTO> page = modelAIQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /model-ais/count} : count all the modelAIS.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countModelAIS(ModelAICriteria criteria) {
        LOG.debug("REST request to count ModelAIS by criteria: {}", criteria);
        return ResponseEntity.ok().body(modelAIQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /model-ais/:id} : get the "id" modelAI.
     *
     * @param id the id of the modelAIDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the modelAIDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ModelAIDTO> getModelAI(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ModelAI : {}", id);
        Optional<ModelAIDTO> modelAIDTO = modelAIService.findOne(id);
        return ResponseUtil.wrapOrNotFound(modelAIDTO);
    }

    /**
     * {@code DELETE  /model-ais/:id} : delete the "id" modelAI.
     *
     * @param id the id of the modelAIDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModelAI(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ModelAI : {}", id);
        modelAIService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
