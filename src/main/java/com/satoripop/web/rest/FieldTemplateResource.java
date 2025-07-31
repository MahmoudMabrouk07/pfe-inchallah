package com.satoripop.web.rest;

import com.satoripop.repository.FieldTemplateRepository;
import com.satoripop.service.FieldTemplateQueryService;
import com.satoripop.service.FieldTemplateService;
import com.satoripop.service.criteria.FieldTemplateCriteria;
import com.satoripop.service.dto.FieldTemplateDTO;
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
 * REST controller for managing {@link com.satoripop.domain.FieldTemplate}.
 */
@RestController
@RequestMapping("/api/field-templates")
public class FieldTemplateResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTemplateResource.class);

    private static final String ENTITY_NAME = "fieldTemplate";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FieldTemplateService fieldTemplateService;

    private final FieldTemplateRepository fieldTemplateRepository;

    private final FieldTemplateQueryService fieldTemplateQueryService;

    public FieldTemplateResource(
        FieldTemplateService fieldTemplateService,
        FieldTemplateRepository fieldTemplateRepository,
        FieldTemplateQueryService fieldTemplateQueryService
    ) {
        this.fieldTemplateService = fieldTemplateService;
        this.fieldTemplateRepository = fieldTemplateRepository;
        this.fieldTemplateQueryService = fieldTemplateQueryService;
    }

    /**
     * {@code POST  /field-templates} : Create a new fieldTemplate.
     *
     * @param fieldTemplateDTO the fieldTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTemplateDTO, or with status {@code 400 (Bad Request)} if the fieldTemplate has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTemplateDTO> createFieldTemplate(@Valid @RequestBody FieldTemplateDTO fieldTemplateDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save FieldTemplate : {}", fieldTemplateDTO);
        if (fieldTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new fieldTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fieldTemplateDTO = fieldTemplateService.save(fieldTemplateDTO);
        return ResponseEntity.created(new URI("/api/field-templates/" + fieldTemplateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fieldTemplateDTO.getId().toString()))
            .body(fieldTemplateDTO);
    }

    /**
     * {@code PUT  /field-templates/:id} : Updates an existing fieldTemplate.
     *
     * @param id the id of the fieldTemplateDTO to save.
     * @param fieldTemplateDTO the fieldTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the fieldTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTemplateDTO> updateFieldTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTemplateDTO fieldTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FieldTemplate : {}, {}", id, fieldTemplateDTO);
        if (fieldTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTemplateDTO = fieldTemplateService.update(fieldTemplateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTemplateDTO.getId().toString()))
            .body(fieldTemplateDTO);
    }

    /**
     * {@code PATCH  /field-templates/:id} : Partial updates given fields of an existing fieldTemplate, field will ignore if it is null
     *
     * @param id the id of the fieldTemplateDTO to save.
     * @param fieldTemplateDTO the fieldTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the fieldTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTemplateDTO> partialUpdateFieldTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTemplateDTO fieldTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update FieldTemplate partially : {}, {}", id, fieldTemplateDTO);
        if (fieldTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTemplateDTO> result = fieldTemplateService.partialUpdate(fieldTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /field-templates} : get all the fieldTemplates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of fieldTemplates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FieldTemplateDTO>> getAllFieldTemplates(
        FieldTemplateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FieldTemplates by criteria: {}", criteria);

        Page<FieldTemplateDTO> page = fieldTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /field-templates/count} : count all the fieldTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFieldTemplates(FieldTemplateCriteria criteria) {
        LOG.debug("REST request to count FieldTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(fieldTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /field-templates/:id} : get the "id" fieldTemplate.
     *
     * @param id the id of the fieldTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTemplateDTO> getFieldTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FieldTemplate : {}", id);
        Optional<FieldTemplateDTO> fieldTemplateDTO = fieldTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fieldTemplateDTO);
    }

    /**
     * {@code DELETE  /field-templates/:id} : delete the "id" fieldTemplate.
     *
     * @param id the id of the fieldTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTemplate : {}", id);
        fieldTemplateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
