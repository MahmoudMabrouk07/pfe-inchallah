package com.satoripop.web.rest;

import static com.satoripop.domain.ClaimAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.Administrator;
import com.satoripop.domain.Agent;
import com.satoripop.domain.Claim;
import com.satoripop.domain.ClaimTemplate;
import com.satoripop.domain.Customer;
import com.satoripop.domain.ModelAI;
import com.satoripop.domain.enumeration.ClaimPriority;
import com.satoripop.domain.enumeration.ClaimStatus;
import com.satoripop.repository.ClaimRepository;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.mapper.ClaimMapper;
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
 * Integration tests for the {@link ClaimResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ClaimResourceIT {

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final ClaimPriority DEFAULT_PRIORITY = ClaimPriority.LOW;
    private static final ClaimPriority UPDATED_PRIORITY = ClaimPriority.MEDIUM;

    private static final ClaimStatus DEFAULT_STATUS = ClaimStatus.NEW;
    private static final ClaimStatus UPDATED_STATUS = ClaimStatus.IN_PROGRESS;

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final Instant DEFAULT_SUBMISSION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_SUBMISSION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_RESOLUTION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_RESOLUTION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Boolean DEFAULT_FRAUD_CONFIRMED = false;
    private static final Boolean UPDATED_FRAUD_CONFIRMED = true;

    private static final String ENTITY_API_URL = "/api/claims";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ClaimRepository claimRepository;

    @Autowired
    private ClaimMapper claimMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restClaimMockMvc;

    private Claim claim;

    private Claim insertedClaim;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Claim createEntity() {
        return new Claim()
            .title(DEFAULT_TITLE)
            .description(DEFAULT_DESCRIPTION)
            .priority(DEFAULT_PRIORITY)
            .status(DEFAULT_STATUS)
            .type(DEFAULT_TYPE)
            .submissionDate(DEFAULT_SUBMISSION_DATE)
            .resolutionDate(DEFAULT_RESOLUTION_DATE)
            .fraudConfirmed(DEFAULT_FRAUD_CONFIRMED);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Claim createUpdatedEntity() {
        return new Claim()
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .priority(UPDATED_PRIORITY)
            .status(UPDATED_STATUS)
            .type(UPDATED_TYPE)
            .submissionDate(UPDATED_SUBMISSION_DATE)
            .resolutionDate(UPDATED_RESOLUTION_DATE)
            .fraudConfirmed(UPDATED_FRAUD_CONFIRMED);
    }

    @BeforeEach
    void initTest() {
        claim = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedClaim != null) {
            claimRepository.delete(insertedClaim);
            insertedClaim = null;
        }
    }

    @Test
    @Transactional
    void createClaim() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);
        var returnedClaimDTO = om.readValue(
            restClaimMockMvc
                .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ClaimDTO.class
        );

        // Validate the Claim in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedClaim = claimMapper.toEntity(returnedClaimDTO);
        assertClaimUpdatableFieldsEquals(returnedClaim, getPersistedClaim(returnedClaim));

        insertedClaim = returnedClaim;
    }

    @Test
    @Transactional
    void createClaimWithExistingId() throws Exception {
        // Create the Claim with an existing ID
        claim.setId(1L);
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claim.setTitle(null);

        // Create the Claim, which fails.
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claim.setDescription(null);

        // Create the Claim, which fails.
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPriorityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claim.setPriority(null);

        // Create the Claim, which fails.
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claim.setStatus(null);

        // Create the Claim, which fails.
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubmissionDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claim.setSubmissionDate(null);

        // Create the Claim, which fails.
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        restClaimMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllClaims() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList
        restClaimMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claim.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)))
            .andExpect(jsonPath("$.[*].submissionDate").value(hasItem(DEFAULT_SUBMISSION_DATE.toString())))
            .andExpect(jsonPath("$.[*].resolutionDate").value(hasItem(DEFAULT_RESOLUTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].fraudConfirmed").value(hasItem(DEFAULT_FRAUD_CONFIRMED)));
    }

    @Test
    @Transactional
    void getClaim() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get the claim
        restClaimMockMvc
            .perform(get(ENTITY_API_URL_ID, claim.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(claim.getId().intValue()))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.priority").value(DEFAULT_PRIORITY.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE))
            .andExpect(jsonPath("$.submissionDate").value(DEFAULT_SUBMISSION_DATE.toString()))
            .andExpect(jsonPath("$.resolutionDate").value(DEFAULT_RESOLUTION_DATE.toString()))
            .andExpect(jsonPath("$.fraudConfirmed").value(DEFAULT_FRAUD_CONFIRMED));
    }

    @Test
    @Transactional
    void getClaimsByIdFiltering() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        Long id = claim.getId();

        defaultClaimFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultClaimFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultClaimFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllClaimsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where title equals to
        defaultClaimFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllClaimsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where title in
        defaultClaimFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllClaimsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where title is not null
        defaultClaimFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where title contains
        defaultClaimFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllClaimsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where title does not contain
        defaultClaimFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllClaimsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where description equals to
        defaultClaimFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllClaimsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where description in
        defaultClaimFiltering("description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION, "description.in=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllClaimsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where description is not null
        defaultClaimFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where description contains
        defaultClaimFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllClaimsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where description does not contain
        defaultClaimFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllClaimsByPriorityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where priority equals to
        defaultClaimFiltering("priority.equals=" + DEFAULT_PRIORITY, "priority.equals=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllClaimsByPriorityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where priority in
        defaultClaimFiltering("priority.in=" + DEFAULT_PRIORITY + "," + UPDATED_PRIORITY, "priority.in=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllClaimsByPriorityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where priority is not null
        defaultClaimFiltering("priority.specified=true", "priority.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where status equals to
        defaultClaimFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where status in
        defaultClaimFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where status is not null
        defaultClaimFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where type equals to
        defaultClaimFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimsByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where type in
        defaultClaimFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimsByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where type is not null
        defaultClaimFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where type contains
        defaultClaimFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimsByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where type does not contain
        defaultClaimFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimsBySubmissionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where submissionDate equals to
        defaultClaimFiltering("submissionDate.equals=" + DEFAULT_SUBMISSION_DATE, "submissionDate.equals=" + UPDATED_SUBMISSION_DATE);
    }

    @Test
    @Transactional
    void getAllClaimsBySubmissionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where submissionDate in
        defaultClaimFiltering(
            "submissionDate.in=" + DEFAULT_SUBMISSION_DATE + "," + UPDATED_SUBMISSION_DATE,
            "submissionDate.in=" + UPDATED_SUBMISSION_DATE
        );
    }

    @Test
    @Transactional
    void getAllClaimsBySubmissionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where submissionDate is not null
        defaultClaimFiltering("submissionDate.specified=true", "submissionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByResolutionDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where resolutionDate equals to
        defaultClaimFiltering("resolutionDate.equals=" + DEFAULT_RESOLUTION_DATE, "resolutionDate.equals=" + UPDATED_RESOLUTION_DATE);
    }

    @Test
    @Transactional
    void getAllClaimsByResolutionDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where resolutionDate in
        defaultClaimFiltering(
            "resolutionDate.in=" + DEFAULT_RESOLUTION_DATE + "," + UPDATED_RESOLUTION_DATE,
            "resolutionDate.in=" + UPDATED_RESOLUTION_DATE
        );
    }

    @Test
    @Transactional
    void getAllClaimsByResolutionDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where resolutionDate is not null
        defaultClaimFiltering("resolutionDate.specified=true", "resolutionDate.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByFraudConfirmedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where fraudConfirmed equals to
        defaultClaimFiltering("fraudConfirmed.equals=" + DEFAULT_FRAUD_CONFIRMED, "fraudConfirmed.equals=" + UPDATED_FRAUD_CONFIRMED);
    }

    @Test
    @Transactional
    void getAllClaimsByFraudConfirmedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where fraudConfirmed in
        defaultClaimFiltering(
            "fraudConfirmed.in=" + DEFAULT_FRAUD_CONFIRMED + "," + UPDATED_FRAUD_CONFIRMED,
            "fraudConfirmed.in=" + UPDATED_FRAUD_CONFIRMED
        );
    }

    @Test
    @Transactional
    void getAllClaimsByFraudConfirmedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        // Get all the claimList where fraudConfirmed is not null
        defaultClaimFiltering("fraudConfirmed.specified=true", "fraudConfirmed.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimsByClaimTemplateIsEqualToSomething() throws Exception {
        ClaimTemplate claimTemplate;
        if (TestUtil.findAll(em, ClaimTemplate.class).isEmpty()) {
            claimRepository.saveAndFlush(claim);
            claimTemplate = ClaimTemplateResourceIT.createEntity();
        } else {
            claimTemplate = TestUtil.findAll(em, ClaimTemplate.class).get(0);
        }
        em.persist(claimTemplate);
        em.flush();
        claim.setClaimTemplate(claimTemplate);
        claimRepository.saveAndFlush(claim);
        Long claimTemplateId = claimTemplate.getId();
        // Get all the claimList where claimTemplate equals to claimTemplateId
        defaultClaimShouldBeFound("claimTemplateId.equals=" + claimTemplateId);

        // Get all the claimList where claimTemplate equals to (claimTemplateId + 1)
        defaultClaimShouldNotBeFound("claimTemplateId.equals=" + (claimTemplateId + 1));
    }

    @Test
    @Transactional
    void getAllClaimsByCustomerIsEqualToSomething() throws Exception {
        Customer customer;
        if (TestUtil.findAll(em, Customer.class).isEmpty()) {
            claimRepository.saveAndFlush(claim);
            customer = CustomerResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, Customer.class).get(0);
        }
        em.persist(customer);
        em.flush();
        claim.setCustomer(customer);
        claimRepository.saveAndFlush(claim);
        Long customerId = customer.getId();
        // Get all the claimList where customer equals to customerId
        defaultClaimShouldBeFound("customerId.equals=" + customerId);

        // Get all the claimList where customer equals to (customerId + 1)
        defaultClaimShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    @Test
    @Transactional
    void getAllClaimsByAgentIsEqualToSomething() throws Exception {
        Agent agent;
        if (TestUtil.findAll(em, Agent.class).isEmpty()) {
            claimRepository.saveAndFlush(claim);
            agent = AgentResourceIT.createEntity();
        } else {
            agent = TestUtil.findAll(em, Agent.class).get(0);
        }
        em.persist(agent);
        em.flush();
        claim.setAgent(agent);
        claimRepository.saveAndFlush(claim);
        Long agentId = agent.getId();
        // Get all the claimList where agent equals to agentId
        defaultClaimShouldBeFound("agentId.equals=" + agentId);

        // Get all the claimList where agent equals to (agentId + 1)
        defaultClaimShouldNotBeFound("agentId.equals=" + (agentId + 1));
    }

    @Test
    @Transactional
    void getAllClaimsByAdministratorIsEqualToSomething() throws Exception {
        Administrator administrator;
        if (TestUtil.findAll(em, Administrator.class).isEmpty()) {
            claimRepository.saveAndFlush(claim);
            administrator = AdministratorResourceIT.createEntity();
        } else {
            administrator = TestUtil.findAll(em, Administrator.class).get(0);
        }
        em.persist(administrator);
        em.flush();
        claim.setAdministrator(administrator);
        claimRepository.saveAndFlush(claim);
        Long administratorId = administrator.getId();
        // Get all the claimList where administrator equals to administratorId
        defaultClaimShouldBeFound("administratorId.equals=" + administratorId);

        // Get all the claimList where administrator equals to (administratorId + 1)
        defaultClaimShouldNotBeFound("administratorId.equals=" + (administratorId + 1));
    }

    @Test
    @Transactional
    void getAllClaimsByModelAIIsEqualToSomething() throws Exception {
        ModelAI modelAI;
        if (TestUtil.findAll(em, ModelAI.class).isEmpty()) {
            claimRepository.saveAndFlush(claim);
            modelAI = ModelAIResourceIT.createEntity();
        } else {
            modelAI = TestUtil.findAll(em, ModelAI.class).get(0);
        }
        em.persist(modelAI);
        em.flush();
        claim.setModelAI(modelAI);
        claimRepository.saveAndFlush(claim);
        Long modelAIId = modelAI.getId();
        // Get all the claimList where modelAI equals to modelAIId
        defaultClaimShouldBeFound("modelAIId.equals=" + modelAIId);

        // Get all the claimList where modelAI equals to (modelAIId + 1)
        defaultClaimShouldNotBeFound("modelAIId.equals=" + (modelAIId + 1));
    }

    private void defaultClaimFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultClaimShouldBeFound(shouldBeFound);
        defaultClaimShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultClaimShouldBeFound(String filter) throws Exception {
        restClaimMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claim.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)))
            .andExpect(jsonPath("$.[*].submissionDate").value(hasItem(DEFAULT_SUBMISSION_DATE.toString())))
            .andExpect(jsonPath("$.[*].resolutionDate").value(hasItem(DEFAULT_RESOLUTION_DATE.toString())))
            .andExpect(jsonPath("$.[*].fraudConfirmed").value(hasItem(DEFAULT_FRAUD_CONFIRMED)));

        // Check, that the count call also returns 1
        restClaimMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultClaimShouldNotBeFound(String filter) throws Exception {
        restClaimMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restClaimMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingClaim() throws Exception {
        // Get the claim
        restClaimMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingClaim() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claim
        Claim updatedClaim = claimRepository.findById(claim.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedClaim are not directly saved in db
        em.detach(updatedClaim);
        updatedClaim
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .priority(UPDATED_PRIORITY)
            .status(UPDATED_STATUS)
            .type(UPDATED_TYPE)
            .submissionDate(UPDATED_SUBMISSION_DATE)
            .resolutionDate(UPDATED_RESOLUTION_DATE)
            .fraudConfirmed(UPDATED_FRAUD_CONFIRMED);
        ClaimDTO claimDTO = claimMapper.toDto(updatedClaim);

        restClaimMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimDTO))
            )
            .andExpect(status().isOk());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedClaimToMatchAllProperties(updatedClaim);
    }

    @Test
    @Transactional
    void putNonExistingClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateClaimWithPatch() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claim using partial update
        Claim partialUpdatedClaim = new Claim();
        partialUpdatedClaim.setId(claim.getId());

        partialUpdatedClaim
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .priority(UPDATED_PRIORITY)
            .status(UPDATED_STATUS)
            .submissionDate(UPDATED_SUBMISSION_DATE)
            .resolutionDate(UPDATED_RESOLUTION_DATE)
            .fraudConfirmed(UPDATED_FRAUD_CONFIRMED);

        restClaimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaim.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaim))
            )
            .andExpect(status().isOk());

        // Validate the Claim in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedClaim, claim), getPersistedClaim(claim));
    }

    @Test
    @Transactional
    void fullUpdateClaimWithPatch() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claim using partial update
        Claim partialUpdatedClaim = new Claim();
        partialUpdatedClaim.setId(claim.getId());

        partialUpdatedClaim
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .priority(UPDATED_PRIORITY)
            .status(UPDATED_STATUS)
            .type(UPDATED_TYPE)
            .submissionDate(UPDATED_SUBMISSION_DATE)
            .resolutionDate(UPDATED_RESOLUTION_DATE)
            .fraudConfirmed(UPDATED_FRAUD_CONFIRMED);

        restClaimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaim.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaim))
            )
            .andExpect(status().isOk());

        // Validate the Claim in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimUpdatableFieldsEquals(partialUpdatedClaim, getPersistedClaim(partialUpdatedClaim));
    }

    @Test
    @Transactional
    void patchNonExistingClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, claimDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamClaim() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claim.setId(longCount.incrementAndGet());

        // Create the Claim
        ClaimDTO claimDTO = claimMapper.toDto(claim);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimMockMvc
            .perform(patch(ENTITY_API_URL).with(csrf()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(claimDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Claim in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteClaim() throws Exception {
        // Initialize the database
        insertedClaim = claimRepository.saveAndFlush(claim);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the claim
        restClaimMockMvc
            .perform(delete(ENTITY_API_URL_ID, claim.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return claimRepository.count();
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

    protected Claim getPersistedClaim(Claim claim) {
        return claimRepository.findById(claim.getId()).orElseThrow();
    }

    protected void assertPersistedClaimToMatchAllProperties(Claim expectedClaim) {
        assertClaimAllPropertiesEquals(expectedClaim, getPersistedClaim(expectedClaim));
    }

    protected void assertPersistedClaimToMatchUpdatableProperties(Claim expectedClaim) {
        assertClaimAllUpdatablePropertiesEquals(expectedClaim, getPersistedClaim(expectedClaim));
    }
}
