package com.satoripop.web.rest;

import static com.satoripop.domain.ModelAIAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.ModelAI;
import com.satoripop.repository.ModelAIRepository;
import com.satoripop.service.dto.ModelAIDTO;
import com.satoripop.service.mapper.ModelAIMapper;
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
 * Integration tests for the {@link ModelAIResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ModelAIResourceIT {

    private static final Double DEFAULT_FRAUD_SCORE = 1D;
    private static final Double UPDATED_FRAUD_SCORE = 2D;
    private static final Double SMALLER_FRAUD_SCORE = 1D - 1D;

    private static final String DEFAULT_CLASSIFICATION = "AAAAAAAAAA";
    private static final String UPDATED_CLASSIFICATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/model-ais";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ModelAIRepository modelAIRepository;

    @Autowired
    private ModelAIMapper modelAIMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restModelAIMockMvc;

    private ModelAI modelAI;

    private ModelAI insertedModelAI;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ModelAI createEntity() {
        return new ModelAI().fraudScore(DEFAULT_FRAUD_SCORE).classification(DEFAULT_CLASSIFICATION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ModelAI createUpdatedEntity() {
        return new ModelAI().fraudScore(UPDATED_FRAUD_SCORE).classification(UPDATED_CLASSIFICATION);
    }

    @BeforeEach
    void initTest() {
        modelAI = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedModelAI != null) {
            modelAIRepository.delete(insertedModelAI);
            insertedModelAI = null;
        }
    }

    @Test
    @Transactional
    void createModelAI() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);
        var returnedModelAIDTO = om.readValue(
            restModelAIMockMvc
                .perform(
                    post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modelAIDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ModelAIDTO.class
        );

        // Validate the ModelAI in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedModelAI = modelAIMapper.toEntity(returnedModelAIDTO);
        assertModelAIUpdatableFieldsEquals(returnedModelAI, getPersistedModelAI(returnedModelAI));

        insertedModelAI = returnedModelAI;
    }

    @Test
    @Transactional
    void createModelAIWithExistingId() throws Exception {
        // Create the ModelAI with an existing ID
        modelAI.setId(1L);
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restModelAIMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modelAIDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFraudScoreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        modelAI.setFraudScore(null);

        // Create the ModelAI, which fails.
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        restModelAIMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modelAIDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkClassificationIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        modelAI.setClassification(null);

        // Create the ModelAI, which fails.
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        restModelAIMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modelAIDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllModelAIS() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(modelAI.getId().intValue())))
            .andExpect(jsonPath("$.[*].fraudScore").value(hasItem(DEFAULT_FRAUD_SCORE)))
            .andExpect(jsonPath("$.[*].classification").value(hasItem(DEFAULT_CLASSIFICATION)));
    }

    @Test
    @Transactional
    void getModelAI() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get the modelAI
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL_ID, modelAI.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(modelAI.getId().intValue()))
            .andExpect(jsonPath("$.fraudScore").value(DEFAULT_FRAUD_SCORE))
            .andExpect(jsonPath("$.classification").value(DEFAULT_CLASSIFICATION));
    }

    @Test
    @Transactional
    void getModelAISByIdFiltering() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        Long id = modelAI.getId();

        defaultModelAIFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultModelAIFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultModelAIFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore equals to
        defaultModelAIFiltering("fraudScore.equals=" + DEFAULT_FRAUD_SCORE, "fraudScore.equals=" + UPDATED_FRAUD_SCORE);
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore in
        defaultModelAIFiltering("fraudScore.in=" + DEFAULT_FRAUD_SCORE + "," + UPDATED_FRAUD_SCORE, "fraudScore.in=" + UPDATED_FRAUD_SCORE);
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore is not null
        defaultModelAIFiltering("fraudScore.specified=true", "fraudScore.specified=false");
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore is greater than or equal to
        defaultModelAIFiltering(
            "fraudScore.greaterThanOrEqual=" + DEFAULT_FRAUD_SCORE,
            "fraudScore.greaterThanOrEqual=" + UPDATED_FRAUD_SCORE
        );
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore is less than or equal to
        defaultModelAIFiltering("fraudScore.lessThanOrEqual=" + DEFAULT_FRAUD_SCORE, "fraudScore.lessThanOrEqual=" + SMALLER_FRAUD_SCORE);
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore is less than
        defaultModelAIFiltering("fraudScore.lessThan=" + UPDATED_FRAUD_SCORE, "fraudScore.lessThan=" + DEFAULT_FRAUD_SCORE);
    }

    @Test
    @Transactional
    void getAllModelAISByFraudScoreIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where fraudScore is greater than
        defaultModelAIFiltering("fraudScore.greaterThan=" + SMALLER_FRAUD_SCORE, "fraudScore.greaterThan=" + DEFAULT_FRAUD_SCORE);
    }

    @Test
    @Transactional
    void getAllModelAISByClassificationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where classification equals to
        defaultModelAIFiltering("classification.equals=" + DEFAULT_CLASSIFICATION, "classification.equals=" + UPDATED_CLASSIFICATION);
    }

    @Test
    @Transactional
    void getAllModelAISByClassificationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where classification in
        defaultModelAIFiltering(
            "classification.in=" + DEFAULT_CLASSIFICATION + "," + UPDATED_CLASSIFICATION,
            "classification.in=" + UPDATED_CLASSIFICATION
        );
    }

    @Test
    @Transactional
    void getAllModelAISByClassificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where classification is not null
        defaultModelAIFiltering("classification.specified=true", "classification.specified=false");
    }

    @Test
    @Transactional
    void getAllModelAISByClassificationContainsSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where classification contains
        defaultModelAIFiltering("classification.contains=" + DEFAULT_CLASSIFICATION, "classification.contains=" + UPDATED_CLASSIFICATION);
    }

    @Test
    @Transactional
    void getAllModelAISByClassificationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        // Get all the modelAIList where classification does not contain
        defaultModelAIFiltering(
            "classification.doesNotContain=" + UPDATED_CLASSIFICATION,
            "classification.doesNotContain=" + DEFAULT_CLASSIFICATION
        );
    }

    private void defaultModelAIFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultModelAIShouldBeFound(shouldBeFound);
        defaultModelAIShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultModelAIShouldBeFound(String filter) throws Exception {
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(modelAI.getId().intValue())))
            .andExpect(jsonPath("$.[*].fraudScore").value(hasItem(DEFAULT_FRAUD_SCORE)))
            .andExpect(jsonPath("$.[*].classification").value(hasItem(DEFAULT_CLASSIFICATION)));

        // Check, that the count call also returns 1
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultModelAIShouldNotBeFound(String filter) throws Exception {
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restModelAIMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingModelAI() throws Exception {
        // Get the modelAI
        restModelAIMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingModelAI() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modelAI
        ModelAI updatedModelAI = modelAIRepository.findById(modelAI.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedModelAI are not directly saved in db
        em.detach(updatedModelAI);
        updatedModelAI.fraudScore(UPDATED_FRAUD_SCORE).classification(UPDATED_CLASSIFICATION);
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(updatedModelAI);

        restModelAIMockMvc
            .perform(
                put(ENTITY_API_URL_ID, modelAIDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isOk());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedModelAIToMatchAllProperties(updatedModelAI);
    }

    @Test
    @Transactional
    void putNonExistingModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(
                put(ENTITY_API_URL_ID, modelAIDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modelAIDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateModelAIWithPatch() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modelAI using partial update
        ModelAI partialUpdatedModelAI = new ModelAI();
        partialUpdatedModelAI.setId(modelAI.getId());

        partialUpdatedModelAI.fraudScore(UPDATED_FRAUD_SCORE);

        restModelAIMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedModelAI.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedModelAI))
            )
            .andExpect(status().isOk());

        // Validate the ModelAI in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModelAIUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedModelAI, modelAI), getPersistedModelAI(modelAI));
    }

    @Test
    @Transactional
    void fullUpdateModelAIWithPatch() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modelAI using partial update
        ModelAI partialUpdatedModelAI = new ModelAI();
        partialUpdatedModelAI.setId(modelAI.getId());

        partialUpdatedModelAI.fraudScore(UPDATED_FRAUD_SCORE).classification(UPDATED_CLASSIFICATION);

        restModelAIMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedModelAI.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedModelAI))
            )
            .andExpect(status().isOk());

        // Validate the ModelAI in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModelAIUpdatableFieldsEquals(partialUpdatedModelAI, getPersistedModelAI(partialUpdatedModelAI));
    }

    @Test
    @Transactional
    void patchNonExistingModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, modelAIDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamModelAI() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modelAI.setId(longCount.incrementAndGet());

        // Create the ModelAI
        ModelAIDTO modelAIDTO = modelAIMapper.toDto(modelAI);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModelAIMockMvc
            .perform(
                patch(ENTITY_API_URL).with(csrf()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(modelAIDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ModelAI in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteModelAI() throws Exception {
        // Initialize the database
        insertedModelAI = modelAIRepository.saveAndFlush(modelAI);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the modelAI
        restModelAIMockMvc
            .perform(delete(ENTITY_API_URL_ID, modelAI.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return modelAIRepository.count();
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

    protected ModelAI getPersistedModelAI(ModelAI modelAI) {
        return modelAIRepository.findById(modelAI.getId()).orElseThrow();
    }

    protected void assertPersistedModelAIToMatchAllProperties(ModelAI expectedModelAI) {
        assertModelAIAllPropertiesEquals(expectedModelAI, getPersistedModelAI(expectedModelAI));
    }

    protected void assertPersistedModelAIToMatchUpdatableProperties(ModelAI expectedModelAI) {
        assertModelAIAllUpdatablePropertiesEquals(expectedModelAI, getPersistedModelAI(expectedModelAI));
    }
}
