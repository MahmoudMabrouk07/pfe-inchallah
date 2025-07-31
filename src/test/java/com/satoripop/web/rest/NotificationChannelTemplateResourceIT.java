package com.satoripop.web.rest;

import static com.satoripop.domain.NotificationChannelTemplateAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.ClaimNotification;
import com.satoripop.domain.NotificationChannel;
import com.satoripop.domain.NotificationChannelTemplate;
import com.satoripop.domain.TemplateNotification;
import com.satoripop.repository.NotificationChannelTemplateRepository;
import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import com.satoripop.service.mapper.NotificationChannelTemplateMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link NotificationChannelTemplateResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class NotificationChannelTemplateResourceIT {

    private static final Long DEFAULT_NOTIFICATION_ID = 1L;
    private static final Long UPDATED_NOTIFICATION_ID = 2L;
    private static final Long SMALLER_NOTIFICATION_ID = 1L - 1L;

    private static final Long DEFAULT_CHANNEL_NOTIFICATION_ID = 1L;
    private static final Long UPDATED_CHANNEL_NOTIFICATION_ID = 2L;
    private static final Long SMALLER_CHANNEL_NOTIFICATION_ID = 1L - 1L;

    private static final String ENTITY_API_URL = "/api/notification-channel-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private NotificationChannelTemplateRepository notificationChannelTemplateRepository;

    @Autowired
    private NotificationChannelTemplateMapper notificationChannelTemplateMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restNotificationChannelTemplateMockMvc;

    private NotificationChannelTemplate notificationChannelTemplate;

    private NotificationChannelTemplate insertedNotificationChannelTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static NotificationChannelTemplate createEntity() {
        return new NotificationChannelTemplate()
            .notificationId(DEFAULT_NOTIFICATION_ID)
            .channelNotificationId(DEFAULT_CHANNEL_NOTIFICATION_ID);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static NotificationChannelTemplate createUpdatedEntity() {
        return new NotificationChannelTemplate()
            .notificationId(UPDATED_NOTIFICATION_ID)
            .channelNotificationId(UPDATED_CHANNEL_NOTIFICATION_ID);
    }

    @BeforeEach
    void initTest() {
        notificationChannelTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedNotificationChannelTemplate != null) {
            notificationChannelTemplateRepository.delete(insertedNotificationChannelTemplate);
            insertedNotificationChannelTemplate = null;
        }
    }

    @Test
    @Transactional
    void createNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );
        var returnedNotificationChannelTemplateDTO = om.readValue(
            restNotificationChannelTemplateMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            NotificationChannelTemplateDTO.class
        );

        // Validate the NotificationChannelTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedNotificationChannelTemplate = notificationChannelTemplateMapper.toEntity(returnedNotificationChannelTemplateDTO);
        assertNotificationChannelTemplateUpdatableFieldsEquals(
            returnedNotificationChannelTemplate,
            getPersistedNotificationChannelTemplate(returnedNotificationChannelTemplate)
        );

        insertedNotificationChannelTemplate = returnedNotificationChannelTemplate;
    }

    @Test
    @Transactional
    void createNotificationChannelTemplateWithExistingId() throws Exception {
        // Create the NotificationChannelTemplate with an existing ID
        notificationChannelTemplate.setId(1L);
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restNotificationChannelTemplateMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplates() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(notificationChannelTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].notificationId").value(hasItem(DEFAULT_NOTIFICATION_ID.intValue())))
            .andExpect(jsonPath("$.[*].channelNotificationId").value(hasItem(DEFAULT_CHANNEL_NOTIFICATION_ID.intValue())));
    }

    @Test
    @Transactional
    void getNotificationChannelTemplate() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get the notificationChannelTemplate
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, notificationChannelTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(notificationChannelTemplate.getId().intValue()))
            .andExpect(jsonPath("$.notificationId").value(DEFAULT_NOTIFICATION_ID.intValue()))
            .andExpect(jsonPath("$.channelNotificationId").value(DEFAULT_CHANNEL_NOTIFICATION_ID.intValue()));
    }

    @Test
    @Transactional
    void getNotificationChannelTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        Long id = notificationChannelTemplate.getId();

        defaultNotificationChannelTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultNotificationChannelTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultNotificationChannelTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId equals to
        defaultNotificationChannelTemplateFiltering(
            "notificationId.equals=" + DEFAULT_NOTIFICATION_ID,
            "notificationId.equals=" + UPDATED_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId in
        defaultNotificationChannelTemplateFiltering(
            "notificationId.in=" + DEFAULT_NOTIFICATION_ID + "," + UPDATED_NOTIFICATION_ID,
            "notificationId.in=" + UPDATED_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId is not null
        defaultNotificationChannelTemplateFiltering("notificationId.specified=true", "notificationId.specified=false");
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId is greater than or equal to
        defaultNotificationChannelTemplateFiltering(
            "notificationId.greaterThanOrEqual=" + DEFAULT_NOTIFICATION_ID,
            "notificationId.greaterThanOrEqual=" + UPDATED_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId is less than or equal to
        defaultNotificationChannelTemplateFiltering(
            "notificationId.lessThanOrEqual=" + DEFAULT_NOTIFICATION_ID,
            "notificationId.lessThanOrEqual=" + SMALLER_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId is less than
        defaultNotificationChannelTemplateFiltering(
            "notificationId.lessThan=" + UPDATED_NOTIFICATION_ID,
            "notificationId.lessThan=" + DEFAULT_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationIdIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where notificationId is greater than
        defaultNotificationChannelTemplateFiltering(
            "notificationId.greaterThan=" + SMALLER_NOTIFICATION_ID,
            "notificationId.greaterThan=" + DEFAULT_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId equals to
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.equals=" + DEFAULT_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.equals=" + UPDATED_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId in
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.in=" + DEFAULT_CHANNEL_NOTIFICATION_ID + "," + UPDATED_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.in=" + UPDATED_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId is not null
        defaultNotificationChannelTemplateFiltering("channelNotificationId.specified=true", "channelNotificationId.specified=false");
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId is greater than or equal to
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.greaterThanOrEqual=" + DEFAULT_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.greaterThanOrEqual=" + UPDATED_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId is less than or equal to
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.lessThanOrEqual=" + DEFAULT_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.lessThanOrEqual=" + SMALLER_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId is less than
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.lessThan=" + UPDATED_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.lessThan=" + DEFAULT_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByChannelNotificationIdIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        // Get all the notificationChannelTemplateList where channelNotificationId is greater than
        defaultNotificationChannelTemplateFiltering(
            "channelNotificationId.greaterThan=" + SMALLER_CHANNEL_NOTIFICATION_ID,
            "channelNotificationId.greaterThan=" + DEFAULT_CHANNEL_NOTIFICATION_ID
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByNotificationChannelIsEqualToSomething() throws Exception {
        NotificationChannel notificationChannel;
        if (TestUtil.findAll(em, NotificationChannel.class).isEmpty()) {
            notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
            notificationChannel = NotificationChannelResourceIT.createEntity();
        } else {
            notificationChannel = TestUtil.findAll(em, NotificationChannel.class).get(0);
        }
        em.persist(notificationChannel);
        em.flush();
        notificationChannelTemplate.setNotificationChannel(notificationChannel);
        notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
        Long notificationChannelId = notificationChannel.getId();
        // Get all the notificationChannelTemplateList where notificationChannel equals to notificationChannelId
        defaultNotificationChannelTemplateShouldBeFound("notificationChannelId.equals=" + notificationChannelId);

        // Get all the notificationChannelTemplateList where notificationChannel equals to (notificationChannelId + 1)
        defaultNotificationChannelTemplateShouldNotBeFound("notificationChannelId.equals=" + (notificationChannelId + 1));
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByTemplateNotificationIsEqualToSomething() throws Exception {
        TemplateNotification templateNotification;
        if (TestUtil.findAll(em, TemplateNotification.class).isEmpty()) {
            notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
            templateNotification = TemplateNotificationResourceIT.createEntity();
        } else {
            templateNotification = TestUtil.findAll(em, TemplateNotification.class).get(0);
        }
        em.persist(templateNotification);
        em.flush();
        notificationChannelTemplate.setTemplateNotification(templateNotification);
        notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
        Long templateNotificationId = templateNotification.getId();
        // Get all the notificationChannelTemplateList where templateNotification equals to templateNotificationId
        defaultNotificationChannelTemplateShouldBeFound("templateNotificationId.equals=" + templateNotificationId);

        // Get all the notificationChannelTemplateList where templateNotification equals to (templateNotificationId + 1)
        defaultNotificationChannelTemplateShouldNotBeFound("templateNotificationId.equals=" + (templateNotificationId + 1));
    }

    @Test
    @Transactional
    void getAllNotificationChannelTemplatesByClaimNotificationIsEqualToSomething() throws Exception {
        ClaimNotification claimNotification;
        if (TestUtil.findAll(em, ClaimNotification.class).isEmpty()) {
            notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
            claimNotification = ClaimNotificationResourceIT.createEntity();
        } else {
            claimNotification = TestUtil.findAll(em, ClaimNotification.class).get(0);
        }
        em.persist(claimNotification);
        em.flush();
        notificationChannelTemplate.setClaimNotification(claimNotification);
        notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);
        Long claimNotificationId = claimNotification.getId();
        // Get all the notificationChannelTemplateList where claimNotification equals to claimNotificationId
        defaultNotificationChannelTemplateShouldBeFound("claimNotificationId.equals=" + claimNotificationId);

        // Get all the notificationChannelTemplateList where claimNotification equals to (claimNotificationId + 1)
        defaultNotificationChannelTemplateShouldNotBeFound("claimNotificationId.equals=" + (claimNotificationId + 1));
    }

    private void defaultNotificationChannelTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultNotificationChannelTemplateShouldBeFound(shouldBeFound);
        defaultNotificationChannelTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultNotificationChannelTemplateShouldBeFound(String filter) throws Exception {
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(notificationChannelTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].notificationId").value(hasItem(DEFAULT_NOTIFICATION_ID.intValue())))
            .andExpect(jsonPath("$.[*].channelNotificationId").value(hasItem(DEFAULT_CHANNEL_NOTIFICATION_ID.intValue())));

        // Check, that the count call also returns 1
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultNotificationChannelTemplateShouldNotBeFound(String filter) throws Exception {
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restNotificationChannelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingNotificationChannelTemplate() throws Exception {
        // Get the notificationChannelTemplate
        restNotificationChannelTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingNotificationChannelTemplate() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannelTemplate
        NotificationChannelTemplate updatedNotificationChannelTemplate = notificationChannelTemplateRepository
            .findById(notificationChannelTemplate.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedNotificationChannelTemplate are not directly saved in db
        em.detach(updatedNotificationChannelTemplate);
        updatedNotificationChannelTemplate.notificationId(UPDATED_NOTIFICATION_ID).channelNotificationId(UPDATED_CHANNEL_NOTIFICATION_ID);
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            updatedNotificationChannelTemplate
        );

        restNotificationChannelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, notificationChannelTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedNotificationChannelTemplateToMatchAllProperties(updatedNotificationChannelTemplate);
    }

    @Test
    @Transactional
    void putNonExistingNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, notificationChannelTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateNotificationChannelTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannelTemplate using partial update
        NotificationChannelTemplate partialUpdatedNotificationChannelTemplate = new NotificationChannelTemplate();
        partialUpdatedNotificationChannelTemplate.setId(notificationChannelTemplate.getId());

        restNotificationChannelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNotificationChannelTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedNotificationChannelTemplate))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannelTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertNotificationChannelTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedNotificationChannelTemplate, notificationChannelTemplate),
            getPersistedNotificationChannelTemplate(notificationChannelTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateNotificationChannelTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannelTemplate using partial update
        NotificationChannelTemplate partialUpdatedNotificationChannelTemplate = new NotificationChannelTemplate();
        partialUpdatedNotificationChannelTemplate.setId(notificationChannelTemplate.getId());

        partialUpdatedNotificationChannelTemplate
            .notificationId(UPDATED_NOTIFICATION_ID)
            .channelNotificationId(UPDATED_CHANNEL_NOTIFICATION_ID);

        restNotificationChannelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNotificationChannelTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedNotificationChannelTemplate))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannelTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertNotificationChannelTemplateUpdatableFieldsEquals(
            partialUpdatedNotificationChannelTemplate,
            getPersistedNotificationChannelTemplate(partialUpdatedNotificationChannelTemplate)
        );
    }

    @Test
    @Transactional
    void patchNonExistingNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, notificationChannelTemplateDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamNotificationChannelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannelTemplate.setId(longCount.incrementAndGet());

        // Create the NotificationChannelTemplate
        NotificationChannelTemplateDTO notificationChannelTemplateDTO = notificationChannelTemplateMapper.toDto(
            notificationChannelTemplate
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the NotificationChannelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteNotificationChannelTemplate() throws Exception {
        // Initialize the database
        insertedNotificationChannelTemplate = notificationChannelTemplateRepository.saveAndFlush(notificationChannelTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the notificationChannelTemplate
        restNotificationChannelTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, notificationChannelTemplate.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return notificationChannelTemplateRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected NotificationChannelTemplate getPersistedNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        return notificationChannelTemplateRepository.findById(notificationChannelTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedNotificationChannelTemplateToMatchAllProperties(
        NotificationChannelTemplate expectedNotificationChannelTemplate
    ) {
        assertNotificationChannelTemplateAllPropertiesEquals(
            expectedNotificationChannelTemplate,
            getPersistedNotificationChannelTemplate(expectedNotificationChannelTemplate)
        );
    }

    protected void assertPersistedNotificationChannelTemplateToMatchUpdatableProperties(
        NotificationChannelTemplate expectedNotificationChannelTemplate
    ) {
        assertNotificationChannelTemplateAllUpdatablePropertiesEquals(
            expectedNotificationChannelTemplate,
            getPersistedNotificationChannelTemplate(expectedNotificationChannelTemplate)
        );
    }
}
