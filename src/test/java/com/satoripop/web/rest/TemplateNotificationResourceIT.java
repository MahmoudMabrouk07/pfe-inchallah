package com.satoripop.web.rest;

import static com.satoripop.domain.TemplateNotificationAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.TemplateNotification;
import com.satoripop.repository.TemplateNotificationRepository;
import com.satoripop.service.dto.TemplateNotificationDTO;
import com.satoripop.service.mapper.TemplateNotificationMapper;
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
 * Integration tests for the {@link TemplateNotificationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TemplateNotificationResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/template-notifications";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TemplateNotificationRepository templateNotificationRepository;

    @Autowired
    private TemplateNotificationMapper templateNotificationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTemplateNotificationMockMvc;

    private TemplateNotification templateNotification;

    private TemplateNotification insertedTemplateNotification;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TemplateNotification createEntity() {
        return new TemplateNotification().name(DEFAULT_NAME).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TemplateNotification createUpdatedEntity() {
        return new TemplateNotification().name(UPDATED_NAME).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        templateNotification = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTemplateNotification != null) {
            templateNotificationRepository.delete(insertedTemplateNotification);
            insertedTemplateNotification = null;
        }
    }

    @Test
    @Transactional
    void createTemplateNotification() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);
        var returnedTemplateNotificationDTO = om.readValue(
            restTemplateNotificationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(templateNotificationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TemplateNotificationDTO.class
        );

        // Validate the TemplateNotification in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTemplateNotification = templateNotificationMapper.toEntity(returnedTemplateNotificationDTO);
        assertTemplateNotificationUpdatableFieldsEquals(
            returnedTemplateNotification,
            getPersistedTemplateNotification(returnedTemplateNotification)
        );

        insertedTemplateNotification = returnedTemplateNotification;
    }

    @Test
    @Transactional
    void createTemplateNotificationWithExistingId() throws Exception {
        // Create the TemplateNotification with an existing ID
        templateNotification.setId(1L);
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTemplateNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        templateNotification.setName(null);

        // Create the TemplateNotification, which fails.
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        restTemplateNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        templateNotification.setType(null);

        // Create the TemplateNotification, which fails.
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        restTemplateNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTemplateNotifications() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(templateNotification.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getTemplateNotification() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get the templateNotification
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL_ID, templateNotification.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(templateNotification.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getTemplateNotificationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        Long id = templateNotification.getId();

        defaultTemplateNotificationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTemplateNotificationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTemplateNotificationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where name equals to
        defaultTemplateNotificationFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where name in
        defaultTemplateNotificationFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where name is not null
        defaultTemplateNotificationFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where name contains
        defaultTemplateNotificationFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where name does not contain
        defaultTemplateNotificationFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where type equals to
        defaultTemplateNotificationFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where type in
        defaultTemplateNotificationFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where type is not null
        defaultTemplateNotificationFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where type contains
        defaultTemplateNotificationFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllTemplateNotificationsByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        // Get all the templateNotificationList where type does not contain
        defaultTemplateNotificationFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultTemplateNotificationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTemplateNotificationShouldBeFound(shouldBeFound);
        defaultTemplateNotificationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTemplateNotificationShouldBeFound(String filter) throws Exception {
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(templateNotification.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTemplateNotificationShouldNotBeFound(String filter) throws Exception {
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTemplateNotificationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTemplateNotification() throws Exception {
        // Get the templateNotification
        restTemplateNotificationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTemplateNotification() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the templateNotification
        TemplateNotification updatedTemplateNotification = templateNotificationRepository
            .findById(templateNotification.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedTemplateNotification are not directly saved in db
        em.detach(updatedTemplateNotification);
        updatedTemplateNotification.name(UPDATED_NAME).type(UPDATED_TYPE);
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(updatedTemplateNotification);

        restTemplateNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, templateNotificationDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isOk());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTemplateNotificationToMatchAllProperties(updatedTemplateNotification);
    }

    @Test
    @Transactional
    void putNonExistingTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, templateNotificationDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTemplateNotificationWithPatch() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the templateNotification using partial update
        TemplateNotification partialUpdatedTemplateNotification = new TemplateNotification();
        partialUpdatedTemplateNotification.setId(templateNotification.getId());

        partialUpdatedTemplateNotification.type(UPDATED_TYPE);

        restTemplateNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTemplateNotification.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTemplateNotification))
            )
            .andExpect(status().isOk());

        // Validate the TemplateNotification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTemplateNotificationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTemplateNotification, templateNotification),
            getPersistedTemplateNotification(templateNotification)
        );
    }

    @Test
    @Transactional
    void fullUpdateTemplateNotificationWithPatch() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the templateNotification using partial update
        TemplateNotification partialUpdatedTemplateNotification = new TemplateNotification();
        partialUpdatedTemplateNotification.setId(templateNotification.getId());

        partialUpdatedTemplateNotification.name(UPDATED_NAME).type(UPDATED_TYPE);

        restTemplateNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTemplateNotification.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTemplateNotification))
            )
            .andExpect(status().isOk());

        // Validate the TemplateNotification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTemplateNotificationUpdatableFieldsEquals(
            partialUpdatedTemplateNotification,
            getPersistedTemplateNotification(partialUpdatedTemplateNotification)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, templateNotificationDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTemplateNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        templateNotification.setId(longCount.incrementAndGet());

        // Create the TemplateNotification
        TemplateNotificationDTO templateNotificationDTO = templateNotificationMapper.toDto(templateNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTemplateNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(templateNotificationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TemplateNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTemplateNotification() throws Exception {
        // Initialize the database
        insertedTemplateNotification = templateNotificationRepository.saveAndFlush(templateNotification);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the templateNotification
        restTemplateNotificationMockMvc
            .perform(delete(ENTITY_API_URL_ID, templateNotification.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return templateNotificationRepository.count();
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

    protected TemplateNotification getPersistedTemplateNotification(TemplateNotification templateNotification) {
        return templateNotificationRepository.findById(templateNotification.getId()).orElseThrow();
    }

    protected void assertPersistedTemplateNotificationToMatchAllProperties(TemplateNotification expectedTemplateNotification) {
        assertTemplateNotificationAllPropertiesEquals(
            expectedTemplateNotification,
            getPersistedTemplateNotification(expectedTemplateNotification)
        );
    }

    protected void assertPersistedTemplateNotificationToMatchUpdatableProperties(TemplateNotification expectedTemplateNotification) {
        assertTemplateNotificationAllUpdatablePropertiesEquals(
            expectedTemplateNotification,
            getPersistedTemplateNotification(expectedTemplateNotification)
        );
    }
}
