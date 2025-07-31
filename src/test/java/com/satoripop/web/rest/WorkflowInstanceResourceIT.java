package com.satoripop.web.rest;

import static com.satoripop.domain.WorkflowInstanceAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.Claim;
import com.satoripop.domain.WorkflowInstance;
import com.satoripop.repository.WorkflowInstanceRepository;
import com.satoripop.service.dto.WorkflowInstanceDTO;
import com.satoripop.service.mapper.WorkflowInstanceMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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
 * Integration tests for the {@link WorkflowInstanceResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class WorkflowInstanceResourceIT {

    private static final String DEFAULT_CURRENT_STEP = "AAAAAAAAAA";
    private static final String UPDATED_CURRENT_STEP = "BBBBBBBBBB";

    private static final Instant DEFAULT_START_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_START_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_END_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_END_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/workflow-instances";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkflowInstanceRepository workflowInstanceRepository;

    @Autowired
    private WorkflowInstanceMapper workflowInstanceMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkflowInstanceMockMvc;

    private WorkflowInstance workflowInstance;

    private WorkflowInstance insertedWorkflowInstance;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkflowInstance createEntity() {
        return new WorkflowInstance()
            .currentStep(DEFAULT_CURRENT_STEP)
            .startDate(DEFAULT_START_DATE)
            .endDate(DEFAULT_END_DATE)
            .description(DEFAULT_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkflowInstance createUpdatedEntity() {
        return new WorkflowInstance()
            .currentStep(UPDATED_CURRENT_STEP)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .description(UPDATED_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        workflowInstance = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkflowInstance != null) {
            workflowInstanceRepository.delete(insertedWorkflowInstance);
            insertedWorkflowInstance = null;
        }
    }

    @Test
    @Transactional
    void createWorkflowInstance() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);
        var returnedWorkflowInstanceDTO = om.readValue(
            restWorkflowInstanceMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(workflowInstanceDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkflowInstanceDTO.class
        );

        // Validate the WorkflowInstance in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkflowInstance = workflowInstanceMapper.toEntity(returnedWorkflowInstanceDTO);
        assertWorkflowInstanceUpdatableFieldsEquals(returnedWorkflowInstance, getPersistedWorkflowInstance(returnedWorkflowInstance));

        insertedWorkflowInstance = returnedWorkflowInstance;
    }

    @Test
    @Transactional
    void createWorkflowInstanceWithExistingId() throws Exception {
        // Create the WorkflowInstance with an existing ID
        workflowInstance.setId(1L);
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkflowInstanceMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCurrentStepIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workflowInstance.setCurrentStep(null);

        // Create the WorkflowInstance, which fails.
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        restWorkflowInstanceMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workflowInstance.setStartDate(null);

        // Create the WorkflowInstance, which fails.
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        restWorkflowInstanceMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkflowInstances() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workflowInstance.getId().intValue())))
            .andExpect(jsonPath("$.[*].currentStep").value(hasItem(DEFAULT_CURRENT_STEP)))
            .andExpect(jsonPath("$.[*].startDate").value(hasItem(DEFAULT_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(DEFAULT_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getWorkflowInstance() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get the workflowInstance
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL_ID, workflowInstance.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workflowInstance.getId().intValue()))
            .andExpect(jsonPath("$.currentStep").value(DEFAULT_CURRENT_STEP))
            .andExpect(jsonPath("$.startDate").value(DEFAULT_START_DATE.toString()))
            .andExpect(jsonPath("$.endDate").value(DEFAULT_END_DATE.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getWorkflowInstancesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        Long id = workflowInstance.getId();

        defaultWorkflowInstanceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkflowInstanceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkflowInstanceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByCurrentStepIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where currentStep equals to
        defaultWorkflowInstanceFiltering("currentStep.equals=" + DEFAULT_CURRENT_STEP, "currentStep.equals=" + UPDATED_CURRENT_STEP);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByCurrentStepIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where currentStep in
        defaultWorkflowInstanceFiltering(
            "currentStep.in=" + DEFAULT_CURRENT_STEP + "," + UPDATED_CURRENT_STEP,
            "currentStep.in=" + UPDATED_CURRENT_STEP
        );
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByCurrentStepIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where currentStep is not null
        defaultWorkflowInstanceFiltering("currentStep.specified=true", "currentStep.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByCurrentStepContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where currentStep contains
        defaultWorkflowInstanceFiltering("currentStep.contains=" + DEFAULT_CURRENT_STEP, "currentStep.contains=" + UPDATED_CURRENT_STEP);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByCurrentStepNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where currentStep does not contain
        defaultWorkflowInstanceFiltering(
            "currentStep.doesNotContain=" + UPDATED_CURRENT_STEP,
            "currentStep.doesNotContain=" + DEFAULT_CURRENT_STEP
        );
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where startDate equals to
        defaultWorkflowInstanceFiltering("startDate.equals=" + DEFAULT_START_DATE, "startDate.equals=" + UPDATED_START_DATE);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where startDate in
        defaultWorkflowInstanceFiltering(
            "startDate.in=" + DEFAULT_START_DATE + "," + UPDATED_START_DATE,
            "startDate.in=" + UPDATED_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where startDate is not null
        defaultWorkflowInstanceFiltering("startDate.specified=true", "startDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where endDate equals to
        defaultWorkflowInstanceFiltering("endDate.equals=" + DEFAULT_END_DATE, "endDate.equals=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where endDate in
        defaultWorkflowInstanceFiltering("endDate.in=" + DEFAULT_END_DATE + "," + UPDATED_END_DATE, "endDate.in=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where endDate is not null
        defaultWorkflowInstanceFiltering("endDate.specified=true", "endDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where description equals to
        defaultWorkflowInstanceFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where description in
        defaultWorkflowInstanceFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where description is not null
        defaultWorkflowInstanceFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where description contains
        defaultWorkflowInstanceFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        // Get all the workflowInstanceList where description does not contain
        defaultWorkflowInstanceFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkflowInstancesByClaimIsEqualToSomething() throws Exception {
        Claim claim;
        if (TestUtil.findAll(em, Claim.class).isEmpty()) {
            workflowInstanceRepository.saveAndFlush(workflowInstance);
            claim = ClaimResourceIT.createEntity();
        } else {
            claim = TestUtil.findAll(em, Claim.class).get(0);
        }
        em.persist(claim);
        em.flush();
        workflowInstance.setClaim(claim);
        workflowInstanceRepository.saveAndFlush(workflowInstance);
        Long claimId = claim.getId();
        // Get all the workflowInstanceList where claim equals to claimId
        defaultWorkflowInstanceShouldBeFound("claimId.equals=" + claimId);

        // Get all the workflowInstanceList where claim equals to (claimId + 1)
        defaultWorkflowInstanceShouldNotBeFound("claimId.equals=" + (claimId + 1));
    }

    private void defaultWorkflowInstanceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkflowInstanceShouldBeFound(shouldBeFound);
        defaultWorkflowInstanceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkflowInstanceShouldBeFound(String filter) throws Exception {
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workflowInstance.getId().intValue())))
            .andExpect(jsonPath("$.[*].currentStep").value(hasItem(DEFAULT_CURRENT_STEP)))
            .andExpect(jsonPath("$.[*].startDate").value(hasItem(DEFAULT_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(DEFAULT_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));

        // Check, that the count call also returns 1
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkflowInstanceShouldNotBeFound(String filter) throws Exception {
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkflowInstanceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkflowInstance() throws Exception {
        // Get the workflowInstance
        restWorkflowInstanceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkflowInstance() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workflowInstance
        WorkflowInstance updatedWorkflowInstance = workflowInstanceRepository.findById(workflowInstance.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkflowInstance are not directly saved in db
        em.detach(updatedWorkflowInstance);
        updatedWorkflowInstance
            .currentStep(UPDATED_CURRENT_STEP)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .description(UPDATED_DESCRIPTION);
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(updatedWorkflowInstance);

        restWorkflowInstanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workflowInstanceDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkflowInstanceToMatchAllProperties(updatedWorkflowInstance);
    }

    @Test
    @Transactional
    void putNonExistingWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workflowInstanceDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkflowInstanceWithPatch() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workflowInstance using partial update
        WorkflowInstance partialUpdatedWorkflowInstance = new WorkflowInstance();
        partialUpdatedWorkflowInstance.setId(workflowInstance.getId());

        partialUpdatedWorkflowInstance.startDate(UPDATED_START_DATE);

        restWorkflowInstanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkflowInstance.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkflowInstance))
            )
            .andExpect(status().isOk());

        // Validate the WorkflowInstance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkflowInstanceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkflowInstance, workflowInstance),
            getPersistedWorkflowInstance(workflowInstance)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkflowInstanceWithPatch() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workflowInstance using partial update
        WorkflowInstance partialUpdatedWorkflowInstance = new WorkflowInstance();
        partialUpdatedWorkflowInstance.setId(workflowInstance.getId());

        partialUpdatedWorkflowInstance
            .currentStep(UPDATED_CURRENT_STEP)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .description(UPDATED_DESCRIPTION);

        restWorkflowInstanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkflowInstance.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkflowInstance))
            )
            .andExpect(status().isOk());

        // Validate the WorkflowInstance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkflowInstanceUpdatableFieldsEquals(
            partialUpdatedWorkflowInstance,
            getPersistedWorkflowInstance(partialUpdatedWorkflowInstance)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workflowInstanceDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkflowInstance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workflowInstance.setId(longCount.incrementAndGet());

        // Create the WorkflowInstance
        WorkflowInstanceDTO workflowInstanceDTO = workflowInstanceMapper.toDto(workflowInstance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkflowInstanceMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workflowInstanceDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkflowInstance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkflowInstance() throws Exception {
        // Initialize the database
        insertedWorkflowInstance = workflowInstanceRepository.saveAndFlush(workflowInstance);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workflowInstance
        restWorkflowInstanceMockMvc
            .perform(delete(ENTITY_API_URL_ID, workflowInstance.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workflowInstanceRepository.count();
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

    protected WorkflowInstance getPersistedWorkflowInstance(WorkflowInstance workflowInstance) {
        return workflowInstanceRepository.findById(workflowInstance.getId()).orElseThrow();
    }

    protected void assertPersistedWorkflowInstanceToMatchAllProperties(WorkflowInstance expectedWorkflowInstance) {
        assertWorkflowInstanceAllPropertiesEquals(expectedWorkflowInstance, getPersistedWorkflowInstance(expectedWorkflowInstance));
    }

    protected void assertPersistedWorkflowInstanceToMatchUpdatableProperties(WorkflowInstance expectedWorkflowInstance) {
        assertWorkflowInstanceAllUpdatablePropertiesEquals(
            expectedWorkflowInstance,
            getPersistedWorkflowInstance(expectedWorkflowInstance)
        );
    }
}
