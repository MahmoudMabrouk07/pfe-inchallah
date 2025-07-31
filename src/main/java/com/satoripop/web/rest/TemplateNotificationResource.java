package com.satoripop.web.rest;

import com.satoripop.repository.TemplateNotificationRepository;
import com.satoripop.service.TemplateNotificationQueryService;
import com.satoripop.service.TemplateNotificationService;
import com.satoripop.service.criteria.TemplateNotificationCriteria;
import com.satoripop.service.dto.TemplateNotificationDTO;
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
 * REST controller for managing {@link com.satoripop.domain.TemplateNotification}.
 */
@RestController
@RequestMapping("/api/template-notifications")
public class TemplateNotificationResource {

    private static final Logger LOG = LoggerFactory.getLogger(TemplateNotificationResource.class);

    private static final String ENTITY_NAME = "templateNotification";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TemplateNotificationService templateNotificationService;

    private final TemplateNotificationRepository templateNotificationRepository;

    private final TemplateNotificationQueryService templateNotificationQueryService;

    public TemplateNotificationResource(
        TemplateNotificationService templateNotificationService,
        TemplateNotificationRepository templateNotificationRepository,
        TemplateNotificationQueryService templateNotificationQueryService
    ) {
        this.templateNotificationService = templateNotificationService;
        this.templateNotificationRepository = templateNotificationRepository;
        this.templateNotificationQueryService = templateNotificationQueryService;
    }

    /**
     * {@code POST  /template-notifications} : Create a new templateNotification.
     *
     * @param templateNotificationDTO the templateNotificationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new templateNotificationDTO, or with status {@code 400 (Bad Request)} if the templateNotification has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TemplateNotificationDTO> createTemplateNotification(
        @Valid @RequestBody TemplateNotificationDTO templateNotificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save TemplateNotification : {}", templateNotificationDTO);
        if (templateNotificationDTO.getId() != null) {
            throw new BadRequestAlertException("A new templateNotification cannot already have an ID", ENTITY_NAME, "idexists");
        }
        templateNotificationDTO = templateNotificationService.save(templateNotificationDTO);
        return ResponseEntity.created(new URI("/api/template-notifications/" + templateNotificationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, templateNotificationDTO.getId().toString()))
            .body(templateNotificationDTO);
    }

    /**
     * {@code PUT  /template-notifications/:id} : Updates an existing templateNotification.
     *
     * @param id the id of the templateNotificationDTO to save.
     * @param templateNotificationDTO the templateNotificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated templateNotificationDTO,
     * or with status {@code 400 (Bad Request)} if the templateNotificationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the templateNotificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TemplateNotificationDTO> updateTemplateNotification(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TemplateNotificationDTO templateNotificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TemplateNotification : {}, {}", id, templateNotificationDTO);
        if (templateNotificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, templateNotificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!templateNotificationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        templateNotificationDTO = templateNotificationService.update(templateNotificationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, templateNotificationDTO.getId().toString()))
            .body(templateNotificationDTO);
    }

    /**
     * {@code PATCH  /template-notifications/:id} : Partial updates given fields of an existing templateNotification, field will ignore if it is null
     *
     * @param id the id of the templateNotificationDTO to save.
     * @param templateNotificationDTO the templateNotificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated templateNotificationDTO,
     * or with status {@code 400 (Bad Request)} if the templateNotificationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the templateNotificationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the templateNotificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TemplateNotificationDTO> partialUpdateTemplateNotification(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TemplateNotificationDTO templateNotificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TemplateNotification partially : {}, {}", id, templateNotificationDTO);
        if (templateNotificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, templateNotificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!templateNotificationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TemplateNotificationDTO> result = templateNotificationService.partialUpdate(templateNotificationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, templateNotificationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /template-notifications} : get all the templateNotifications.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of templateNotifications in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TemplateNotificationDTO>> getAllTemplateNotifications(
        TemplateNotificationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TemplateNotifications by criteria: {}", criteria);

        Page<TemplateNotificationDTO> page = templateNotificationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /template-notifications/count} : count all the templateNotifications.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTemplateNotifications(TemplateNotificationCriteria criteria) {
        LOG.debug("REST request to count TemplateNotifications by criteria: {}", criteria);
        return ResponseEntity.ok().body(templateNotificationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /template-notifications/:id} : get the "id" templateNotification.
     *
     * @param id the id of the templateNotificationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the templateNotificationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TemplateNotificationDTO> getTemplateNotification(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TemplateNotification : {}", id);
        Optional<TemplateNotificationDTO> templateNotificationDTO = templateNotificationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(templateNotificationDTO);
    }

    /**
     * {@code DELETE  /template-notifications/:id} : delete the "id" templateNotification.
     *
     * @param id the id of the templateNotificationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTemplateNotification(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TemplateNotification : {}", id);
        templateNotificationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
