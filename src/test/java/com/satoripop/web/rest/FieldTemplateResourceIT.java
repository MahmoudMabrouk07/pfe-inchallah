package com.satoripop.web.rest;

import static com.satoripop.domain.FieldTemplateAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.ClaimTemplate;
import com.satoripop.domain.FieldTemplate;
import com.satoripop.repository.FieldTemplateRepository;
import com.satoripop.service.dto.FieldTemplateDTO;
import com.satoripop.service.mapper.FieldTemplateMapper;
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
 * Integration tests for the {@link FieldTemplateResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTemplateResourceIT {

    private static final String DEFAULT_FIELD_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIELD_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_FIELD_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_FIELD_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REGEX_VALIDATION = "AAAAAAAAAA";
    private static final String UPDATED_REGEX_VALIDATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTemplateRepository fieldTemplateRepository;

    @Autowired
    private FieldTemplateMapper fieldTemplateMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTemplateMockMvc;

    private FieldTemplate fieldTemplate;

    private FieldTemplate insertedFieldTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTemplate createEntity() {
        return new FieldTemplate().fieldName(DEFAULT_FIELD_NAME).fieldType(DEFAULT_FIELD_TYPE).regexValidation(DEFAULT_REGEX_VALIDATION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTemplate createUpdatedEntity() {
        return new FieldTemplate().fieldName(UPDATED_FIELD_NAME).fieldType(UPDATED_FIELD_TYPE).regexValidation(UPDATED_REGEX_VALIDATION);
    }

    @BeforeEach
    void initTest() {
        fieldTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTemplate != null) {
            fieldTemplateRepository.delete(insertedFieldTemplate);
            insertedFieldTemplate = null;
        }
    }

    @Test
    @Transactional
    void createFieldTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);
        var returnedFieldTemplateDTO = om.readValue(
            restFieldTemplateMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(fieldTemplateDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTemplateDTO.class
        );

        // Validate the FieldTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFieldTemplate = fieldTemplateMapper.toEntity(returnedFieldTemplateDTO);
        assertFieldTemplateUpdatableFieldsEquals(returnedFieldTemplate, getPersistedFieldTemplate(returnedFieldTemplate));

        insertedFieldTemplate = returnedFieldTemplate;
    }

    @Test
    @Transactional
    void createFieldTemplateWithExistingId() throws Exception {
        // Create the FieldTemplate with an existing ID
        fieldTemplate.setId(1L);
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFieldNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTemplate.setFieldName(null);

        // Create the FieldTemplate, which fails.
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        restFieldTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFieldTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTemplate.setFieldType(null);

        // Create the FieldTemplate, which fails.
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        restFieldTemplateMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTemplates() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].fieldName").value(hasItem(DEFAULT_FIELD_NAME)))
            .andExpect(jsonPath("$.[*].fieldType").value(hasItem(DEFAULT_FIELD_TYPE)))
            .andExpect(jsonPath("$.[*].regexValidation").value(hasItem(DEFAULT_REGEX_VALIDATION)));
    }

    @Test
    @Transactional
    void getFieldTemplate() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get the fieldTemplate
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTemplate.getId().intValue()))
            .andExpect(jsonPath("$.fieldName").value(DEFAULT_FIELD_NAME))
            .andExpect(jsonPath("$.fieldType").value(DEFAULT_FIELD_TYPE))
            .andExpect(jsonPath("$.regexValidation").value(DEFAULT_REGEX_VALIDATION));
    }

    @Test
    @Transactional
    void getFieldTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        Long id = fieldTemplate.getId();

        defaultFieldTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFieldTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFieldTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldName equals to
        defaultFieldTemplateFiltering("fieldName.equals=" + DEFAULT_FIELD_NAME, "fieldName.equals=" + UPDATED_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldName in
        defaultFieldTemplateFiltering(
            "fieldName.in=" + DEFAULT_FIELD_NAME + "," + UPDATED_FIELD_NAME,
            "fieldName.in=" + UPDATED_FIELD_NAME
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldName is not null
        defaultFieldTemplateFiltering("fieldName.specified=true", "fieldName.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldNameContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldName contains
        defaultFieldTemplateFiltering("fieldName.contains=" + DEFAULT_FIELD_NAME, "fieldName.contains=" + UPDATED_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldName does not contain
        defaultFieldTemplateFiltering("fieldName.doesNotContain=" + UPDATED_FIELD_NAME, "fieldName.doesNotContain=" + DEFAULT_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldType equals to
        defaultFieldTemplateFiltering("fieldType.equals=" + DEFAULT_FIELD_TYPE, "fieldType.equals=" + UPDATED_FIELD_TYPE);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldType in
        defaultFieldTemplateFiltering(
            "fieldType.in=" + DEFAULT_FIELD_TYPE + "," + UPDATED_FIELD_TYPE,
            "fieldType.in=" + UPDATED_FIELD_TYPE
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldType is not null
        defaultFieldTemplateFiltering("fieldType.specified=true", "fieldType.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldType contains
        defaultFieldTemplateFiltering("fieldType.contains=" + DEFAULT_FIELD_TYPE, "fieldType.contains=" + UPDATED_FIELD_TYPE);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByFieldTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where fieldType does not contain
        defaultFieldTemplateFiltering("fieldType.doesNotContain=" + UPDATED_FIELD_TYPE, "fieldType.doesNotContain=" + DEFAULT_FIELD_TYPE);
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByRegexValidationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where regexValidation equals to
        defaultFieldTemplateFiltering(
            "regexValidation.equals=" + DEFAULT_REGEX_VALIDATION,
            "regexValidation.equals=" + UPDATED_REGEX_VALIDATION
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByRegexValidationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where regexValidation in
        defaultFieldTemplateFiltering(
            "regexValidation.in=" + DEFAULT_REGEX_VALIDATION + "," + UPDATED_REGEX_VALIDATION,
            "regexValidation.in=" + UPDATED_REGEX_VALIDATION
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByRegexValidationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where regexValidation is not null
        defaultFieldTemplateFiltering("regexValidation.specified=true", "regexValidation.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByRegexValidationContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where regexValidation contains
        defaultFieldTemplateFiltering(
            "regexValidation.contains=" + DEFAULT_REGEX_VALIDATION,
            "regexValidation.contains=" + UPDATED_REGEX_VALIDATION
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByRegexValidationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        // Get all the fieldTemplateList where regexValidation does not contain
        defaultFieldTemplateFiltering(
            "regexValidation.doesNotContain=" + UPDATED_REGEX_VALIDATION,
            "regexValidation.doesNotContain=" + DEFAULT_REGEX_VALIDATION
        );
    }

    @Test
    @Transactional
    void getAllFieldTemplatesByClaimTemplateIsEqualToSomething() throws Exception {
        ClaimTemplate claimTemplate;
        if (TestUtil.findAll(em, ClaimTemplate.class).isEmpty()) {
            fieldTemplateRepository.saveAndFlush(fieldTemplate);
            claimTemplate = ClaimTemplateResourceIT.createEntity();
        } else {
            claimTemplate = TestUtil.findAll(em, ClaimTemplate.class).get(0);
        }
        em.persist(claimTemplate);
        em.flush();
        fieldTemplate.setClaimTemplate(claimTemplate);
        fieldTemplateRepository.saveAndFlush(fieldTemplate);
        Long claimTemplateId = claimTemplate.getId();
        // Get all the fieldTemplateList where claimTemplate equals to claimTemplateId
        defaultFieldTemplateShouldBeFound("claimTemplateId.equals=" + claimTemplateId);

        // Get all the fieldTemplateList where claimTemplate equals to (claimTemplateId + 1)
        defaultFieldTemplateShouldNotBeFound("claimTemplateId.equals=" + (claimTemplateId + 1));
    }

    private void defaultFieldTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFieldTemplateShouldBeFound(shouldBeFound);
        defaultFieldTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFieldTemplateShouldBeFound(String filter) throws Exception {
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].fieldName").value(hasItem(DEFAULT_FIELD_NAME)))
            .andExpect(jsonPath("$.[*].fieldType").value(hasItem(DEFAULT_FIELD_TYPE)))
            .andExpect(jsonPath("$.[*].regexValidation").value(hasItem(DEFAULT_REGEX_VALIDATION)));

        // Check, that the count call also returns 1
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFieldTemplateShouldNotBeFound(String filter) throws Exception {
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFieldTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFieldTemplate() throws Exception {
        // Get the fieldTemplate
        restFieldTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTemplate() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTemplate
        FieldTemplate updatedFieldTemplate = fieldTemplateRepository.findById(fieldTemplate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTemplate are not directly saved in db
        em.detach(updatedFieldTemplate);
        updatedFieldTemplate.fieldName(UPDATED_FIELD_NAME).fieldType(UPDATED_FIELD_TYPE).regexValidation(UPDATED_REGEX_VALIDATION);
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(updatedFieldTemplate);

        restFieldTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTemplateToMatchAllProperties(updatedFieldTemplate);
    }

    @Test
    @Transactional
    void putNonExistingFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTemplateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTemplate using partial update
        FieldTemplate partialUpdatedFieldTemplate = new FieldTemplate();
        partialUpdatedFieldTemplate.setId(fieldTemplate.getId());

        restFieldTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTemplate))
            )
            .andExpect(status().isOk());

        // Validate the FieldTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTemplate, fieldTemplate),
            getPersistedFieldTemplate(fieldTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTemplate using partial update
        FieldTemplate partialUpdatedFieldTemplate = new FieldTemplate();
        partialUpdatedFieldTemplate.setId(fieldTemplate.getId());

        partialUpdatedFieldTemplate.fieldName(UPDATED_FIELD_NAME).fieldType(UPDATED_FIELD_TYPE).regexValidation(UPDATED_REGEX_VALIDATION);

        restFieldTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTemplate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTemplate))
            )
            .andExpect(status().isOk());

        // Validate the FieldTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTemplateUpdatableFieldsEquals(partialUpdatedFieldTemplate, getPersistedFieldTemplate(partialUpdatedFieldTemplate));
    }

    @Test
    @Transactional
    void patchNonExistingFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTemplateDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTemplate.setId(longCount.incrementAndGet());

        // Create the FieldTemplate
        FieldTemplateDTO fieldTemplateDTO = fieldTemplateMapper.toDto(fieldTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTemplate() throws Exception {
        // Initialize the database
        insertedFieldTemplate = fieldTemplateRepository.saveAndFlush(fieldTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTemplate
        restFieldTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTemplate.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTemplateRepository.count();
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

    protected FieldTemplate getPersistedFieldTemplate(FieldTemplate fieldTemplate) {
        return fieldTemplateRepository.findById(fieldTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTemplateToMatchAllProperties(FieldTemplate expectedFieldTemplate) {
        assertFieldTemplateAllPropertiesEquals(expectedFieldTemplate, getPersistedFieldTemplate(expectedFieldTemplate));
    }

    protected void assertPersistedFieldTemplateToMatchUpdatableProperties(FieldTemplate expectedFieldTemplate) {
        assertFieldTemplateAllUpdatablePropertiesEquals(expectedFieldTemplate, getPersistedFieldTemplate(expectedFieldTemplate));
    }
}
