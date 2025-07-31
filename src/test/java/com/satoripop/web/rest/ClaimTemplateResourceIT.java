package com.satoripop.web.rest;

import static com.satoripop.domain.ClaimTemplateAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.ClaimTemplate;
import com.satoripop.repository.ClaimTemplateRepository;
import com.satoripop.service.dto.ClaimTemplateDTO;
import com.satoripop.service.mapper.ClaimTemplateMapper;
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
 * Integration tests for the {@link ClaimTemplateResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ClaimTemplateResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/claim-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ClaimTemplateRepository claimTemplateRepository;

    @Autowired
    private ClaimTemplateMapper claimTemplateMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restClaimTemplateMockMvc;

    private ClaimTemplate claimTemplate;

    private ClaimTemplate insertedClaimTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimTemplate createEntity() {
        return new ClaimTemplate().name(DEFAULT_NAME).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimTemplate createUpdatedEntity() {
        return new ClaimTemplate().name(UPDATED_NAME).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        claimTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedClaimTemplate != null) {
            claimTemplateRepository.delete(insertedClaimTemplate);
            insertedClaimTemplate = null;
        }
    }

    @Test
    @Transactional
    void createClaimTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);
        var returnedClaimTemplateDTO = om.readValue(
            restClaimTemplateMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(claimTemplateDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ClaimTemplateDTO.class
        );

        // Validate the ClaimTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedClaimTemplate = claimTemplateMapper.toEntity(returnedClaimTemplateDTO);
        assertClaimTemplateUpdatableFieldsEquals(returnedClaimTemplate, getPersistedClaimTemplate(returnedClaimTemplate));

        insertedClaimTemplate = returnedClaimTemplate;
    }

    @Test
    @Transactional
    void createClaimTemplateWithExistingId() throws Exception {
        // Create the ClaimTemplate with an existing ID
        claimTemplate.setId(1L);
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restClaimTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimTemplate.setName(null);

        // Create the ClaimTemplate, which fails.
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        restClaimTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimTemplate.setType(null);

        // Create the ClaimTemplate, which fails.
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        restClaimTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllClaimTemplates() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getClaimTemplate() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get the claimTemplate
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, claimTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(claimTemplate.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getClaimTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        Long id = claimTemplate.getId();

        defaultClaimTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultClaimTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultClaimTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where name equals to
        defaultClaimTemplateFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where name in
        defaultClaimTemplateFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where name is not null
        defaultClaimTemplateFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where name contains
        defaultClaimTemplateFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where name does not contain
        defaultClaimTemplateFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where type equals to
        defaultClaimTemplateFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where type in
        defaultClaimTemplateFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where type is not null
        defaultClaimTemplateFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where type contains
        defaultClaimTemplateFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimTemplatesByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        // Get all the claimTemplateList where type does not contain
        defaultClaimTemplateFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultClaimTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultClaimTemplateShouldBeFound(shouldBeFound);
        defaultClaimTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultClaimTemplateShouldBeFound(String filter) throws Exception {
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultClaimTemplateShouldNotBeFound(String filter) throws Exception {
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restClaimTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingClaimTemplate() throws Exception {
        // Get the claimTemplate
        restClaimTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingClaimTemplate() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimTemplate
        ClaimTemplate updatedClaimTemplate = claimTemplateRepository.findById(claimTemplate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedClaimTemplate are not directly saved in db
        em.detach(updatedClaimTemplate);
        updatedClaimTemplate.name(UPDATED_NAME).type(UPDATED_TYPE);
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(updatedClaimTemplate);

        restClaimTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedClaimTemplateToMatchAllProperties(updatedClaimTemplate);
    }

    @Test
    @Transactional
    void putNonExistingClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateClaimTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimTemplate using partial update
        ClaimTemplate partialUpdatedClaimTemplate = new ClaimTemplate();
        partialUpdatedClaimTemplate.setId(claimTemplate.getId());

        partialUpdatedClaimTemplate.type(UPDATED_TYPE);

        restClaimTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ClaimTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedClaimTemplate, claimTemplate),
            getPersistedClaimTemplate(claimTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateClaimTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimTemplate using partial update
        ClaimTemplate partialUpdatedClaimTemplate = new ClaimTemplate();
        partialUpdatedClaimTemplate.setId(claimTemplate.getId());

        partialUpdatedClaimTemplate.name(UPDATED_NAME).type(UPDATED_TYPE);

        restClaimTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ClaimTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimTemplateUpdatableFieldsEquals(partialUpdatedClaimTemplate, getPersistedClaimTemplate(partialUpdatedClaimTemplate));
    }

    @Test
    @Transactional
    void patchNonExistingClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, claimTemplateDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamClaimTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimTemplate.setId(longCount.incrementAndGet());

        // Create the ClaimTemplate
        ClaimTemplateDTO claimTemplateDTO = claimTemplateMapper.toDto(claimTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteClaimTemplate() throws Exception {
        // Initialize the database
        insertedClaimTemplate = claimTemplateRepository.saveAndFlush(claimTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the claimTemplate
        restClaimTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, claimTemplate.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return claimTemplateRepository.count();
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

    protected ClaimTemplate getPersistedClaimTemplate(ClaimTemplate claimTemplate) {
        return claimTemplateRepository.findById(claimTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedClaimTemplateToMatchAllProperties(ClaimTemplate expectedClaimTemplate) {
        assertClaimTemplateAllPropertiesEquals(expectedClaimTemplate, getPersistedClaimTemplate(expectedClaimTemplate));
    }

    protected void assertPersistedClaimTemplateToMatchUpdatableProperties(ClaimTemplate expectedClaimTemplate) {
        assertClaimTemplateAllUpdatablePropertiesEquals(expectedClaimTemplate, getPersistedClaimTemplate(expectedClaimTemplate));
    }
}
