package com.satoripop.web.rest;

import static com.satoripop.domain.NotificationChannelAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.NotificationChannel;
import com.satoripop.domain.TemplateNotification;
import com.satoripop.repository.NotificationChannelRepository;
import com.satoripop.service.dto.NotificationChannelDTO;
import com.satoripop.service.mapper.NotificationChannelMapper;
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
 * Integration tests for the {@link NotificationChannelResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class NotificationChannelResourceIT {

    private static final String DEFAULT_NOTIFICATION_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_NOTIFICATION_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_CONFIGURATION = "AAAAAAAAAA";
    private static final String UPDATED_CONFIGURATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/notification-channels";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private NotificationChannelRepository notificationChannelRepository;

    @Autowired
    private NotificationChannelMapper notificationChannelMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restNotificationChannelMockMvc;

    private NotificationChannel notificationChannel;

    private NotificationChannel insertedNotificationChannel;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static NotificationChannel createEntity() {
        return new NotificationChannel().notificationType(DEFAULT_NOTIFICATION_TYPE).configuration(DEFAULT_CONFIGURATION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static NotificationChannel createUpdatedEntity() {
        return new NotificationChannel().notificationType(UPDATED_NOTIFICATION_TYPE).configuration(UPDATED_CONFIGURATION);
    }

    @BeforeEach
    void initTest() {
        notificationChannel = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedNotificationChannel != null) {
            notificationChannelRepository.delete(insertedNotificationChannel);
            insertedNotificationChannel = null;
        }
    }

    @Test
    @Transactional
    void createNotificationChannel() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);
        var returnedNotificationChannelDTO = om.readValue(
            restNotificationChannelMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(notificationChannelDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            NotificationChannelDTO.class
        );

        // Validate the NotificationChannel in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedNotificationChannel = notificationChannelMapper.toEntity(returnedNotificationChannelDTO);
        assertNotificationChannelUpdatableFieldsEquals(
            returnedNotificationChannel,
            getPersistedNotificationChannel(returnedNotificationChannel)
        );

        insertedNotificationChannel = returnedNotificationChannel;
    }

    @Test
    @Transactional
    void createNotificationChannelWithExistingId() throws Exception {
        // Create the NotificationChannel with an existing ID
        notificationChannel.setId(1L);
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restNotificationChannelMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNotificationTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        notificationChannel.setNotificationType(null);

        // Create the NotificationChannel, which fails.
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        restNotificationChannelMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkConfigurationIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        notificationChannel.setConfiguration(null);

        // Create the NotificationChannel, which fails.
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        restNotificationChannelMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllNotificationChannels() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(notificationChannel.getId().intValue())))
            .andExpect(jsonPath("$.[*].notificationType").value(hasItem(DEFAULT_NOTIFICATION_TYPE)))
            .andExpect(jsonPath("$.[*].configuration").value(hasItem(DEFAULT_CONFIGURATION)));
    }

    @Test
    @Transactional
    void getNotificationChannel() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get the notificationChannel
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL_ID, notificationChannel.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(notificationChannel.getId().intValue()))
            .andExpect(jsonPath("$.notificationType").value(DEFAULT_NOTIFICATION_TYPE))
            .andExpect(jsonPath("$.configuration").value(DEFAULT_CONFIGURATION));
    }

    @Test
    @Transactional
    void getNotificationChannelsByIdFiltering() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        Long id = notificationChannel.getId();

        defaultNotificationChannelFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultNotificationChannelFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultNotificationChannelFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByNotificationTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where notificationType equals to
        defaultNotificationChannelFiltering(
            "notificationType.equals=" + DEFAULT_NOTIFICATION_TYPE,
            "notificationType.equals=" + UPDATED_NOTIFICATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByNotificationTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where notificationType in
        defaultNotificationChannelFiltering(
            "notificationType.in=" + DEFAULT_NOTIFICATION_TYPE + "," + UPDATED_NOTIFICATION_TYPE,
            "notificationType.in=" + UPDATED_NOTIFICATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByNotificationTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where notificationType is not null
        defaultNotificationChannelFiltering("notificationType.specified=true", "notificationType.specified=false");
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByNotificationTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where notificationType contains
        defaultNotificationChannelFiltering(
            "notificationType.contains=" + DEFAULT_NOTIFICATION_TYPE,
            "notificationType.contains=" + UPDATED_NOTIFICATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByNotificationTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where notificationType does not contain
        defaultNotificationChannelFiltering(
            "notificationType.doesNotContain=" + UPDATED_NOTIFICATION_TYPE,
            "notificationType.doesNotContain=" + DEFAULT_NOTIFICATION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByConfigurationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where configuration equals to
        defaultNotificationChannelFiltering(
            "configuration.equals=" + DEFAULT_CONFIGURATION,
            "configuration.equals=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByConfigurationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where configuration in
        defaultNotificationChannelFiltering(
            "configuration.in=" + DEFAULT_CONFIGURATION + "," + UPDATED_CONFIGURATION,
            "configuration.in=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByConfigurationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where configuration is not null
        defaultNotificationChannelFiltering("configuration.specified=true", "configuration.specified=false");
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByConfigurationContainsSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where configuration contains
        defaultNotificationChannelFiltering(
            "configuration.contains=" + DEFAULT_CONFIGURATION,
            "configuration.contains=" + UPDATED_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByConfigurationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        // Get all the notificationChannelList where configuration does not contain
        defaultNotificationChannelFiltering(
            "configuration.doesNotContain=" + UPDATED_CONFIGURATION,
            "configuration.doesNotContain=" + DEFAULT_CONFIGURATION
        );
    }

    @Test
    @Transactional
    void getAllNotificationChannelsByTemplateNotificationIsEqualToSomething() throws Exception {
        TemplateNotification templateNotification;
        if (TestUtil.findAll(em, TemplateNotification.class).isEmpty()) {
            notificationChannelRepository.saveAndFlush(notificationChannel);
            templateNotification = TemplateNotificationResourceIT.createEntity();
        } else {
            templateNotification = TestUtil.findAll(em, TemplateNotification.class).get(0);
        }
        em.persist(templateNotification);
        em.flush();
        notificationChannel.setTemplateNotification(templateNotification);
        notificationChannelRepository.saveAndFlush(notificationChannel);
        Long templateNotificationId = templateNotification.getId();
        // Get all the notificationChannelList where templateNotification equals to templateNotificationId
        defaultNotificationChannelShouldBeFound("templateNotificationId.equals=" + templateNotificationId);

        // Get all the notificationChannelList where templateNotification equals to (templateNotificationId + 1)
        defaultNotificationChannelShouldNotBeFound("templateNotificationId.equals=" + (templateNotificationId + 1));
    }

    private void defaultNotificationChannelFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultNotificationChannelShouldBeFound(shouldBeFound);
        defaultNotificationChannelShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultNotificationChannelShouldBeFound(String filter) throws Exception {
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(notificationChannel.getId().intValue())))
            .andExpect(jsonPath("$.[*].notificationType").value(hasItem(DEFAULT_NOTIFICATION_TYPE)))
            .andExpect(jsonPath("$.[*].configuration").value(hasItem(DEFAULT_CONFIGURATION)));

        // Check, that the count call also returns 1
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultNotificationChannelShouldNotBeFound(String filter) throws Exception {
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restNotificationChannelMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingNotificationChannel() throws Exception {
        // Get the notificationChannel
        restNotificationChannelMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingNotificationChannel() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannel
        NotificationChannel updatedNotificationChannel = notificationChannelRepository.findById(notificationChannel.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedNotificationChannel are not directly saved in db
        em.detach(updatedNotificationChannel);
        updatedNotificationChannel.notificationType(UPDATED_NOTIFICATION_TYPE).configuration(UPDATED_CONFIGURATION);
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(updatedNotificationChannel);

        restNotificationChannelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, notificationChannelDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedNotificationChannelToMatchAllProperties(updatedNotificationChannel);
    }

    @Test
    @Transactional
    void putNonExistingNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, notificationChannelDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateNotificationChannelWithPatch() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannel using partial update
        NotificationChannel partialUpdatedNotificationChannel = new NotificationChannel();
        partialUpdatedNotificationChannel.setId(notificationChannel.getId());

        partialUpdatedNotificationChannel.configuration(UPDATED_CONFIGURATION);

        restNotificationChannelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNotificationChannel.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedNotificationChannel))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertNotificationChannelUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedNotificationChannel, notificationChannel),
            getPersistedNotificationChannel(notificationChannel)
        );
    }

    @Test
    @Transactional
    void fullUpdateNotificationChannelWithPatch() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the notificationChannel using partial update
        NotificationChannel partialUpdatedNotificationChannel = new NotificationChannel();
        partialUpdatedNotificationChannel.setId(notificationChannel.getId());

        partialUpdatedNotificationChannel.notificationType(UPDATED_NOTIFICATION_TYPE).configuration(UPDATED_CONFIGURATION);

        restNotificationChannelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNotificationChannel.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedNotificationChannel))
            )
            .andExpect(status().isOk());

        // Validate the NotificationChannel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertNotificationChannelUpdatableFieldsEquals(
            partialUpdatedNotificationChannel,
            getPersistedNotificationChannel(partialUpdatedNotificationChannel)
        );
    }

    @Test
    @Transactional
    void patchNonExistingNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, notificationChannelDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamNotificationChannel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        notificationChannel.setId(longCount.incrementAndGet());

        // Create the NotificationChannel
        NotificationChannelDTO notificationChannelDTO = notificationChannelMapper.toDto(notificationChannel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNotificationChannelMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(notificationChannelDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the NotificationChannel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteNotificationChannel() throws Exception {
        // Initialize the database
        insertedNotificationChannel = notificationChannelRepository.saveAndFlush(notificationChannel);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the notificationChannel
        restNotificationChannelMockMvc
            .perform(delete(ENTITY_API_URL_ID, notificationChannel.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return notificationChannelRepository.count();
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

    protected NotificationChannel getPersistedNotificationChannel(NotificationChannel notificationChannel) {
        return notificationChannelRepository.findById(notificationChannel.getId()).orElseThrow();
    }

    protected void assertPersistedNotificationChannelToMatchAllProperties(NotificationChannel expectedNotificationChannel) {
        assertNotificationChannelAllPropertiesEquals(
            expectedNotificationChannel,
            getPersistedNotificationChannel(expectedNotificationChannel)
        );
    }

    protected void assertPersistedNotificationChannelToMatchUpdatableProperties(NotificationChannel expectedNotificationChannel) {
        assertNotificationChannelAllUpdatablePropertiesEquals(
            expectedNotificationChannel,
            getPersistedNotificationChannel(expectedNotificationChannel)
        );
    }
}
