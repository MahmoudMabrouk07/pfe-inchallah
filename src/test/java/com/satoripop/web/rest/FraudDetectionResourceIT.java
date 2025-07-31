package com.satoripop.web.rest;

import static com.satoripop.domain.FraudDetectionAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.FraudDetection;
import com.satoripop.domain.ModelAI;
import com.satoripop.repository.FraudDetectionRepository;
import com.satoripop.service.dto.FraudDetectionDTO;
import com.satoripop.service.mapper.FraudDetectionMapper;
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
 * Integration tests for the {@link FraudDetectionResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FraudDetectionResourceIT {

    private static final Long DEFAULT_MODEL = 1L;
    private static final Long UPDATED_MODEL = 2L;
    private static final Long SMALLER_MODEL = 1L - 1L;

    private static final Double DEFAULT_SCORE = 1D;
    private static final Double UPDATED_SCORE = 2D;
    private static final Double SMALLER_SCORE = 1D - 1D;

    private static final Instant DEFAULT_DETECTION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DETECTION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_RISK_LEVEL = "AAAAAAAAAA";
    private static final String UPDATED_RISK_LEVEL = "BBBBBBBBBB";

    private static final String DEFAULT_DETAILS = "AAAAAAAAAA";
    private static final String UPDATED_DETAILS = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/fraud-detections";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FraudDetectionRepository fraudDetectionRepository;

    @Autowired
    private FraudDetectionMapper fraudDetectionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFraudDetectionMockMvc;

    private FraudDetection fraudDetection;

    private FraudDetection insertedFraudDetection;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FraudDetection createEntity() {
        return new FraudDetection()
            .model(DEFAULT_MODEL)
            .score(DEFAULT_SCORE)
            .detectionDate(DEFAULT_DETECTION_DATE)
            .riskLevel(DEFAULT_RISK_LEVEL)
            .details(DEFAULT_DETAILS);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FraudDetection createUpdatedEntity() {
        return new FraudDetection()
            .model(UPDATED_MODEL)
            .score(UPDATED_SCORE)
            .detectionDate(UPDATED_DETECTION_DATE)
            .riskLevel(UPDATED_RISK_LEVEL)
            .details(UPDATED_DETAILS);
    }

    @BeforeEach
    void initTest() {
        fraudDetection = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFraudDetection != null) {
            fraudDetectionRepository.delete(insertedFraudDetection);
            insertedFraudDetection = null;
        }
    }

    @Test
    @Transactional
    void createFraudDetection() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);
        var returnedFraudDetectionDTO = om.readValue(
            restFraudDetectionMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(fraudDetectionDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FraudDetectionDTO.class
        );

        // Validate the FraudDetection in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFraudDetection = fraudDetectionMapper.toEntity(returnedFraudDetectionDTO);
        assertFraudDetectionUpdatableFieldsEquals(returnedFraudDetection, getPersistedFraudDetection(returnedFraudDetection));

        insertedFraudDetection = returnedFraudDetection;
    }

    @Test
    @Transactional
    void createFraudDetectionWithExistingId() throws Exception {
        // Create the FraudDetection with an existing ID
        fraudDetection.setId(1L);
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFraudDetectionMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkScoreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fraudDetection.setScore(null);

        // Create the FraudDetection, which fails.
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        restFraudDetectionMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDetectionDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fraudDetection.setDetectionDate(null);

        // Create the FraudDetection, which fails.
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        restFraudDetectionMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRiskLevelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fraudDetection.setRiskLevel(null);

        // Create the FraudDetection, which fails.
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        restFraudDetectionMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDetailsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fraudDetection.setDetails(null);

        // Create the FraudDetection, which fails.
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        restFraudDetectionMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFraudDetections() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fraudDetection.getId().intValue())))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL.intValue())))
            .andExpect(jsonPath("$.[*].score").value(hasItem(DEFAULT_SCORE)))
            .andExpect(jsonPath("$.[*].detectionDate").value(hasItem(DEFAULT_DETECTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].riskLevel").value(hasItem(DEFAULT_RISK_LEVEL)))
            .andExpect(jsonPath("$.[*].details").value(hasItem(DEFAULT_DETAILS)));
    }

    @Test
    @Transactional
    void getFraudDetection() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get the fraudDetection
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL_ID, fraudDetection.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fraudDetection.getId().intValue()))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL.intValue()))
            .andExpect(jsonPath("$.score").value(DEFAULT_SCORE))
            .andExpect(jsonPath("$.detectionDate").value(DEFAULT_DETECTION_DATE.toString()))
            .andExpect(jsonPath("$.riskLevel").value(DEFAULT_RISK_LEVEL))
            .andExpect(jsonPath("$.details").value(DEFAULT_DETAILS));
    }

    @Test
    @Transactional
    void getFraudDetectionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        Long id = fraudDetection.getId();

        defaultFraudDetectionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFraudDetectionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFraudDetectionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model equals to
        defaultFraudDetectionFiltering("model.equals=" + DEFAULT_MODEL, "model.equals=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model in
        defaultFraudDetectionFiltering("model.in=" + DEFAULT_MODEL + "," + UPDATED_MODEL, "model.in=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model is not null
        defaultFraudDetectionFiltering("model.specified=true", "model.specified=false");
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model is greater than or equal to
        defaultFraudDetectionFiltering("model.greaterThanOrEqual=" + DEFAULT_MODEL, "model.greaterThanOrEqual=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model is less than or equal to
        defaultFraudDetectionFiltering("model.lessThanOrEqual=" + DEFAULT_MODEL, "model.lessThanOrEqual=" + SMALLER_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model is less than
        defaultFraudDetectionFiltering("model.lessThan=" + UPDATED_MODEL, "model.lessThan=" + DEFAULT_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where model is greater than
        defaultFraudDetectionFiltering("model.greaterThan=" + SMALLER_MODEL, "model.greaterThan=" + DEFAULT_MODEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score equals to
        defaultFraudDetectionFiltering("score.equals=" + DEFAULT_SCORE, "score.equals=" + UPDATED_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score in
        defaultFraudDetectionFiltering("score.in=" + DEFAULT_SCORE + "," + UPDATED_SCORE, "score.in=" + UPDATED_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score is not null
        defaultFraudDetectionFiltering("score.specified=true", "score.specified=false");
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score is greater than or equal to
        defaultFraudDetectionFiltering("score.greaterThanOrEqual=" + DEFAULT_SCORE, "score.greaterThanOrEqual=" + UPDATED_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score is less than or equal to
        defaultFraudDetectionFiltering("score.lessThanOrEqual=" + DEFAULT_SCORE, "score.lessThanOrEqual=" + SMALLER_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score is less than
        defaultFraudDetectionFiltering("score.lessThan=" + UPDATED_SCORE, "score.lessThan=" + DEFAULT_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByScoreIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where score is greater than
        defaultFraudDetectionFiltering("score.greaterThan=" + SMALLER_SCORE, "score.greaterThan=" + DEFAULT_SCORE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetectionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where detectionDate equals to
        defaultFraudDetectionFiltering("detectionDate.equals=" + DEFAULT_DETECTION_DATE, "detectionDate.equals=" + UPDATED_DETECTION_DATE);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetectionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where detectionDate in
        defaultFraudDetectionFiltering(
            "detectionDate.in=" + DEFAULT_DETECTION_DATE + "," + UPDATED_DETECTION_DATE,
            "detectionDate.in=" + UPDATED_DETECTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetectionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where detectionDate is not null
        defaultFraudDetectionFiltering("detectionDate.specified=true", "detectionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByRiskLevelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where riskLevel equals to
        defaultFraudDetectionFiltering("riskLevel.equals=" + DEFAULT_RISK_LEVEL, "riskLevel.equals=" + UPDATED_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByRiskLevelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where riskLevel in
        defaultFraudDetectionFiltering(
            "riskLevel.in=" + DEFAULT_RISK_LEVEL + "," + UPDATED_RISK_LEVEL,
            "riskLevel.in=" + UPDATED_RISK_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByRiskLevelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where riskLevel is not null
        defaultFraudDetectionFiltering("riskLevel.specified=true", "riskLevel.specified=false");
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByRiskLevelContainsSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where riskLevel contains
        defaultFraudDetectionFiltering("riskLevel.contains=" + DEFAULT_RISK_LEVEL, "riskLevel.contains=" + UPDATED_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByRiskLevelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where riskLevel does not contain
        defaultFraudDetectionFiltering("riskLevel.doesNotContain=" + UPDATED_RISK_LEVEL, "riskLevel.doesNotContain=" + DEFAULT_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetailsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where details equals to
        defaultFraudDetectionFiltering("details.equals=" + DEFAULT_DETAILS, "details.equals=" + UPDATED_DETAILS);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetailsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where details in
        defaultFraudDetectionFiltering("details.in=" + DEFAULT_DETAILS + "," + UPDATED_DETAILS, "details.in=" + UPDATED_DETAILS);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetailsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where details is not null
        defaultFraudDetectionFiltering("details.specified=true", "details.specified=false");
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetailsContainsSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where details contains
        defaultFraudDetectionFiltering("details.contains=" + DEFAULT_DETAILS, "details.contains=" + UPDATED_DETAILS);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByDetailsNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        // Get all the fraudDetectionList where details does not contain
        defaultFraudDetectionFiltering("details.doesNotContain=" + UPDATED_DETAILS, "details.doesNotContain=" + DEFAULT_DETAILS);
    }

    @Test
    @Transactional
    void getAllFraudDetectionsByModelAIIsEqualToSomething() throws Exception {
        ModelAI modelAI;
        if (TestUtil.findAll(em, ModelAI.class).isEmpty()) {
            fraudDetectionRepository.saveAndFlush(fraudDetection);
            modelAI = ModelAIResourceIT.createEntity();
        } else {
            modelAI = TestUtil.findAll(em, ModelAI.class).get(0);
        }
        em.persist(modelAI);
        em.flush();
        fraudDetection.setModelAI(modelAI);
        fraudDetectionRepository.saveAndFlush(fraudDetection);
        Long modelAIId = modelAI.getId();
        // Get all the fraudDetectionList where modelAI equals to modelAIId
        defaultFraudDetectionShouldBeFound("modelAIId.equals=" + modelAIId);

        // Get all the fraudDetectionList where modelAI equals to (modelAIId + 1)
        defaultFraudDetectionShouldNotBeFound("modelAIId.equals=" + (modelAIId + 1));
    }

    private void defaultFraudDetectionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFraudDetectionShouldBeFound(shouldBeFound);
        defaultFraudDetectionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFraudDetectionShouldBeFound(String filter) throws Exception {
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fraudDetection.getId().intValue())))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL.intValue())))
            .andExpect(jsonPath("$.[*].score").value(hasItem(DEFAULT_SCORE)))
            .andExpect(jsonPath("$.[*].detectionDate").value(hasItem(DEFAULT_DETECTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].riskLevel").value(hasItem(DEFAULT_RISK_LEVEL)))
            .andExpect(jsonPath("$.[*].details").value(hasItem(DEFAULT_DETAILS)));

        // Check, that the count call also returns 1
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFraudDetectionShouldNotBeFound(String filter) throws Exception {
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFraudDetectionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFraudDetection() throws Exception {
        // Get the fraudDetection
        restFraudDetectionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFraudDetection() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fraudDetection
        FraudDetection updatedFraudDetection = fraudDetectionRepository.findById(fraudDetection.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFraudDetection are not directly saved in db
        em.detach(updatedFraudDetection);
        updatedFraudDetection
            .model(UPDATED_MODEL)
            .score(UPDATED_SCORE)
            .detectionDate(UPDATED_DETECTION_DATE)
            .riskLevel(UPDATED_RISK_LEVEL)
            .details(UPDATED_DETAILS);
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(updatedFraudDetection);

        restFraudDetectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fraudDetectionDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isOk());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFraudDetectionToMatchAllProperties(updatedFraudDetection);
    }

    @Test
    @Transactional
    void putNonExistingFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fraudDetectionDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFraudDetectionWithPatch() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fraudDetection using partial update
        FraudDetection partialUpdatedFraudDetection = new FraudDetection();
        partialUpdatedFraudDetection.setId(fraudDetection.getId());

        partialUpdatedFraudDetection.score(UPDATED_SCORE).riskLevel(UPDATED_RISK_LEVEL);

        restFraudDetectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFraudDetection.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFraudDetection))
            )
            .andExpect(status().isOk());

        // Validate the FraudDetection in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFraudDetectionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFraudDetection, fraudDetection),
            getPersistedFraudDetection(fraudDetection)
        );
    }

    @Test
    @Transactional
    void fullUpdateFraudDetectionWithPatch() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fraudDetection using partial update
        FraudDetection partialUpdatedFraudDetection = new FraudDetection();
        partialUpdatedFraudDetection.setId(fraudDetection.getId());

        partialUpdatedFraudDetection
            .model(UPDATED_MODEL)
            .score(UPDATED_SCORE)
            .detectionDate(UPDATED_DETECTION_DATE)
            .riskLevel(UPDATED_RISK_LEVEL)
            .details(UPDATED_DETAILS);

        restFraudDetectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFraudDetection.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFraudDetection))
            )
            .andExpect(status().isOk());

        // Validate the FraudDetection in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFraudDetectionUpdatableFieldsEquals(partialUpdatedFraudDetection, getPersistedFraudDetection(partialUpdatedFraudDetection));
    }

    @Test
    @Transactional
    void patchNonExistingFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fraudDetectionDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFraudDetection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fraudDetection.setId(longCount.incrementAndGet());

        // Create the FraudDetection
        FraudDetectionDTO fraudDetectionDTO = fraudDetectionMapper.toDto(fraudDetection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFraudDetectionMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fraudDetectionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FraudDetection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFraudDetection() throws Exception {
        // Initialize the database
        insertedFraudDetection = fraudDetectionRepository.saveAndFlush(fraudDetection);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fraudDetection
        restFraudDetectionMockMvc
            .perform(delete(ENTITY_API_URL_ID, fraudDetection.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fraudDetectionRepository.count();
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

    protected FraudDetection getPersistedFraudDetection(FraudDetection fraudDetection) {
        return fraudDetectionRepository.findById(fraudDetection.getId()).orElseThrow();
    }

    protected void assertPersistedFraudDetectionToMatchAllProperties(FraudDetection expectedFraudDetection) {
        assertFraudDetectionAllPropertiesEquals(expectedFraudDetection, getPersistedFraudDetection(expectedFraudDetection));
    }

    protected void assertPersistedFraudDetectionToMatchUpdatableProperties(FraudDetection expectedFraudDetection) {
        assertFraudDetectionAllUpdatablePropertiesEquals(expectedFraudDetection, getPersistedFraudDetection(expectedFraudDetection));
    }
}
