package com.satoripop.web.rest;

import com.satoripop.repository.NotificationChannelTemplateRepository;
import com.satoripop.service.NotificationChannelTemplateQueryService;
import com.satoripop.service.NotificationChannelTemplateService;
import com.satoripop.service.criteria.NotificationChannelTemplateCriteria;
import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import com.satoripop.web.rest.errors.BadRequestAlertException;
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
 * REST controller for managing {@link com.satoripop.domain.NotificationChannelTemplate}.
 */
@RestController
@RequestMapping("/api/notification-channel-templates")
public class NotificationChannelTemplateResource {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelTemplateResource.class);

    private static final String ENTITY_NAME = "notificationChannelTemplate";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final NotificationChannelTemplateService notificationChannelTemplateService;

    private final NotificationChannelTemplateRepository notificationChannelTemplateRepository;

    private final NotificationChannelTemplateQueryService notificationChannelTemplateQueryService;

    public NotificationChannelTemplateResource(
        NotificationChannelTemplateService notificationChannelTemplateService,
        NotificationChannelTemplateRepository notificationChannelTemplateRepository,
        NotificationChannelTemplateQueryService notificationChannelTemplateQueryService
    ) {
        this.notificationChannelTemplateService = notificationChannelTemplateService;
        this.notificationChannelTemplateRepository = notificationChannelTemplateRepository;
        this.notificationChannelTemplateQueryService = notificationChannelTemplateQueryService;
    }

    /**
     * {@code POST  /notification-channel-templates} : Create a new notificationChannelTemplate.
     *
     * @param notificationChannelTemplateDTO the notificationChannelTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new notificationChannelTemplateDTO, or with status {@code 400 (Bad Request)} if the notificationChannelTemplate has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<NotificationChannelTemplateDTO> createNotificationChannelTemplate(
        @RequestBody NotificationChannelTemplateDTO notificationChannelTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save NotificationChannelTemplate : {}", notificationChannelTemplateDTO);
        if (notificationChannelTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new notificationChannelTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        notificationChannelTemplateDTO = notificationChannelTemplateService.save(notificationChannelTemplateDTO);
        return ResponseEntity.created(new URI("/api/notification-channel-templates/" + notificationChannelTemplateDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, notificationChannelTemplateDTO.getId().toString())
            )
            .body(notificationChannelTemplateDTO);
    }

    /**
     * {@code PUT  /notification-channel-templates/:id} : Updates an existing notificationChannelTemplate.
     *
     * @param id the id of the notificationChannelTemplateDTO to save.
     * @param notificationChannelTemplateDTO the notificationChannelTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notificationChannelTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the notificationChannelTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the notificationChannelTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<NotificationChannelTemplateDTO> updateNotificationChannelTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody NotificationChannelTemplateDTO notificationChannelTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update NotificationChannelTemplate : {}, {}", id, notificationChannelTemplateDTO);
        if (notificationChannelTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notificationChannelTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notificationChannelTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        notificationChannelTemplateDTO = notificationChannelTemplateService.update(notificationChannelTemplateDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notificationChannelTemplateDTO.getId().toString())
            )
            .body(notificationChannelTemplateDTO);
    }

    /**
     * {@code PATCH  /notification-channel-templates/:id} : Partial updates given fields of an existing notificationChannelTemplate, field will ignore if it is null
     *
     * @param id the id of the notificationChannelTemplateDTO to save.
     * @param notificationChannelTemplateDTO the notificationChannelTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notificationChannelTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the notificationChannelTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the notificationChannelTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the notificationChannelTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<NotificationChannelTemplateDTO> partialUpdateNotificationChannelTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody NotificationChannelTemplateDTO notificationChannelTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update NotificationChannelTemplate partially : {}, {}", id, notificationChannelTemplateDTO);
        if (notificationChannelTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notificationChannelTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notificationChannelTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<NotificationChannelTemplateDTO> result = notificationChannelTemplateService.partialUpdate(notificationChannelTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notificationChannelTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /notification-channel-templates} : get all the notificationChannelTemplates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of notificationChannelTemplates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<NotificationChannelTemplateDTO>> getAllNotificationChannelTemplates(
        NotificationChannelTemplateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get NotificationChannelTemplates by criteria: {}", criteria);

        Page<NotificationChannelTemplateDTO> page = notificationChannelTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /notification-channel-templates/count} : count all the notificationChannelTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countNotificationChannelTemplates(NotificationChannelTemplateCriteria criteria) {
        LOG.debug("REST request to count NotificationChannelTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(notificationChannelTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /notification-channel-templates/:id} : get the "id" notificationChannelTemplate.
     *
     * @param id the id of the notificationChannelTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the notificationChannelTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<NotificationChannelTemplateDTO> getNotificationChannelTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get NotificationChannelTemplate : {}", id);
        Optional<NotificationChannelTemplateDTO> notificationChannelTemplateDTO = notificationChannelTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(notificationChannelTemplateDTO);
    }

    /**
     * {@code DELETE  /notification-channel-templates/:id} : delete the "id" notificationChannelTemplate.
     *
     * @param id the id of the notificationChannelTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotificationChannelTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete NotificationChannelTemplate : {}", id);
        notificationChannelTemplateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
