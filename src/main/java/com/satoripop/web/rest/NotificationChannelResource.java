package com.satoripop.web.rest;

import com.satoripop.repository.NotificationChannelRepository;
import com.satoripop.service.NotificationChannelQueryService;
import com.satoripop.service.NotificationChannelService;
import com.satoripop.service.criteria.NotificationChannelCriteria;
import com.satoripop.service.dto.NotificationChannelDTO;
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
 * REST controller for managing {@link com.satoripop.domain.NotificationChannel}.
 */
@RestController
@RequestMapping("/api/notification-channels")
public class NotificationChannelResource {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationChannelResource.class);

    private static final String ENTITY_NAME = "notificationChannel";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final NotificationChannelService notificationChannelService;

    private final NotificationChannelRepository notificationChannelRepository;

    private final NotificationChannelQueryService notificationChannelQueryService;

    public NotificationChannelResource(
        NotificationChannelService notificationChannelService,
        NotificationChannelRepository notificationChannelRepository,
        NotificationChannelQueryService notificationChannelQueryService
    ) {
        this.notificationChannelService = notificationChannelService;
        this.notificationChannelRepository = notificationChannelRepository;
        this.notificationChannelQueryService = notificationChannelQueryService;
    }

    /**
     * {@code POST  /notification-channels} : Create a new notificationChannel.
     *
     * @param notificationChannelDTO the notificationChannelDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new notificationChannelDTO, or with status {@code 400 (Bad Request)} if the notificationChannel has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<NotificationChannelDTO> createNotificationChannel(
        @Valid @RequestBody NotificationChannelDTO notificationChannelDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save NotificationChannel : {}", notificationChannelDTO);
        if (notificationChannelDTO.getId() != null) {
            throw new BadRequestAlertException("A new notificationChannel cannot already have an ID", ENTITY_NAME, "idexists");
        }
        notificationChannelDTO = notificationChannelService.save(notificationChannelDTO);
        return ResponseEntity.created(new URI("/api/notification-channels/" + notificationChannelDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, notificationChannelDTO.getId().toString()))
            .body(notificationChannelDTO);
    }

    /**
     * {@code PUT  /notification-channels/:id} : Updates an existing notificationChannel.
     *
     * @param id the id of the notificationChannelDTO to save.
     * @param notificationChannelDTO the notificationChannelDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notificationChannelDTO,
     * or with status {@code 400 (Bad Request)} if the notificationChannelDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the notificationChannelDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<NotificationChannelDTO> updateNotificationChannel(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody NotificationChannelDTO notificationChannelDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update NotificationChannel : {}, {}", id, notificationChannelDTO);
        if (notificationChannelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notificationChannelDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notificationChannelRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        notificationChannelDTO = notificationChannelService.update(notificationChannelDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notificationChannelDTO.getId().toString()))
            .body(notificationChannelDTO);
    }

    /**
     * {@code PATCH  /notification-channels/:id} : Partial updates given fields of an existing notificationChannel, field will ignore if it is null
     *
     * @param id the id of the notificationChannelDTO to save.
     * @param notificationChannelDTO the notificationChannelDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notificationChannelDTO,
     * or with status {@code 400 (Bad Request)} if the notificationChannelDTO is not valid,
     * or with status {@code 404 (Not Found)} if the notificationChannelDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the notificationChannelDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<NotificationChannelDTO> partialUpdateNotificationChannel(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody NotificationChannelDTO notificationChannelDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update NotificationChannel partially : {}, {}", id, notificationChannelDTO);
        if (notificationChannelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notificationChannelDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notificationChannelRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<NotificationChannelDTO> result = notificationChannelService.partialUpdate(notificationChannelDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notificationChannelDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /notification-channels} : get all the notificationChannels.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of notificationChannels in body.
     */
    @GetMapping("")
    public ResponseEntity<List<NotificationChannelDTO>> getAllNotificationChannels(
        NotificationChannelCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get NotificationChannels by criteria: {}", criteria);

        Page<NotificationChannelDTO> page = notificationChannelQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /notification-channels/count} : count all the notificationChannels.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countNotificationChannels(NotificationChannelCriteria criteria) {
        LOG.debug("REST request to count NotificationChannels by criteria: {}", criteria);
        return ResponseEntity.ok().body(notificationChannelQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /notification-channels/:id} : get the "id" notificationChannel.
     *
     * @param id the id of the notificationChannelDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the notificationChannelDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<NotificationChannelDTO> getNotificationChannel(@PathVariable("id") Long id) {
        LOG.debug("REST request to get NotificationChannel : {}", id);
        Optional<NotificationChannelDTO> notificationChannelDTO = notificationChannelService.findOne(id);
        return ResponseUtil.wrapOrNotFound(notificationChannelDTO);
    }

    /**
     * {@code DELETE  /notification-channels/:id} : delete the "id" notificationChannel.
     *
     * @param id the id of the notificationChannelDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotificationChannel(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete NotificationChannel : {}", id);
        notificationChannelService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
