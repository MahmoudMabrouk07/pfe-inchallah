package com.satoripop.web.rest;

import static com.satoripop.domain.ClaimNotificationAsserts.*;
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
import com.satoripop.domain.ClaimNotification;
import com.satoripop.domain.Customer;
import com.satoripop.repository.ClaimNotificationRepository;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.service.mapper.ClaimNotificationMapper;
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
 * Integration tests for the {@link ClaimNotificationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ClaimNotificationResourceIT {

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final Instant DEFAULT_SENT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_SENT_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/claim-notifications";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ClaimNotificationRepository claimNotificationRepository;

    @Autowired
    private ClaimNotificationMapper claimNotificationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restClaimNotificationMockMvc;

    private ClaimNotification claimNotification;

    private ClaimNotification insertedClaimNotification;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimNotification createEntity() {
        return new ClaimNotification().message(DEFAULT_MESSAGE).sentDate(DEFAULT_SENT_DATE).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimNotification createUpdatedEntity() {
        return new ClaimNotification().message(UPDATED_MESSAGE).sentDate(UPDATED_SENT_DATE).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        claimNotification = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedClaimNotification != null) {
            claimNotificationRepository.delete(insertedClaimNotification);
            insertedClaimNotification = null;
        }
    }

    @Test
    @Transactional
    void createClaimNotification() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);
        var returnedClaimNotificationDTO = om.readValue(
            restClaimNotificationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(claimNotificationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ClaimNotificationDTO.class
        );

        // Validate the ClaimNotification in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedClaimNotification = claimNotificationMapper.toEntity(returnedClaimNotificationDTO);
        assertClaimNotificationUpdatableFieldsEquals(returnedClaimNotification, getPersistedClaimNotification(returnedClaimNotification));

        insertedClaimNotification = returnedClaimNotification;
    }

    @Test
    @Transactional
    void createClaimNotificationWithExistingId() throws Exception {
        // Create the ClaimNotification with an existing ID
        claimNotification.setId(1L);
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restClaimNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMessageIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimNotification.setMessage(null);

        // Create the ClaimNotification, which fails.
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        restClaimNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSentDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimNotification.setSentDate(null);

        // Create the ClaimNotification, which fails.
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        restClaimNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimNotification.setType(null);

        // Create the ClaimNotification, which fails.
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        restClaimNotificationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllClaimNotifications() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimNotification.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].sentDate").value(hasItem(DEFAULT_SENT_DATE.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getClaimNotification() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get the claimNotification
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL_ID, claimNotification.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(claimNotification.getId().intValue()))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.sentDate").value(DEFAULT_SENT_DATE.toString()))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getClaimNotificationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        Long id = claimNotification.getId();

        defaultClaimNotificationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultClaimNotificationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultClaimNotificationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where message equals to
        defaultClaimNotificationFiltering("message.equals=" + DEFAULT_MESSAGE, "message.equals=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where message in
        defaultClaimNotificationFiltering("message.in=" + DEFAULT_MESSAGE + "," + UPDATED_MESSAGE, "message.in=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where message is not null
        defaultClaimNotificationFiltering("message.specified=true", "message.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where message contains
        defaultClaimNotificationFiltering("message.contains=" + DEFAULT_MESSAGE, "message.contains=" + UPDATED_MESSAGE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where message does not contain
        defaultClaimNotificationFiltering("message.doesNotContain=" + UPDATED_MESSAGE, "message.doesNotContain=" + DEFAULT_MESSAGE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsBySentDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where sentDate equals to
        defaultClaimNotificationFiltering("sentDate.equals=" + DEFAULT_SENT_DATE, "sentDate.equals=" + UPDATED_SENT_DATE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsBySentDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where sentDate in
        defaultClaimNotificationFiltering("sentDate.in=" + DEFAULT_SENT_DATE + "," + UPDATED_SENT_DATE, "sentDate.in=" + UPDATED_SENT_DATE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsBySentDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where sentDate is not null
        defaultClaimNotificationFiltering("sentDate.specified=true", "sentDate.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where type equals to
        defaultClaimNotificationFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where type in
        defaultClaimNotificationFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where type is not null
        defaultClaimNotificationFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where type contains
        defaultClaimNotificationFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        // Get all the claimNotificationList where type does not contain
        defaultClaimNotificationFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByClaimIsEqualToSomething() throws Exception {
        Claim claim;
        if (TestUtil.findAll(em, Claim.class).isEmpty()) {
            claimNotificationRepository.saveAndFlush(claimNotification);
            claim = ClaimResourceIT.createEntity();
        } else {
            claim = TestUtil.findAll(em, Claim.class).get(0);
        }
        em.persist(claim);
        em.flush();
        claimNotification.setClaim(claim);
        claimNotificationRepository.saveAndFlush(claimNotification);
        Long claimId = claim.getId();
        // Get all the claimNotificationList where claim equals to claimId
        defaultClaimNotificationShouldBeFound("claimId.equals=" + claimId);

        // Get all the claimNotificationList where claim equals to (claimId + 1)
        defaultClaimNotificationShouldNotBeFound("claimId.equals=" + (claimId + 1));
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByCustomerIsEqualToSomething() throws Exception {
        Customer customer;
        if (TestUtil.findAll(em, Customer.class).isEmpty()) {
            claimNotificationRepository.saveAndFlush(claimNotification);
            customer = CustomerResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, Customer.class).get(0);
        }
        em.persist(customer);
        em.flush();
        claimNotification.setCustomer(customer);
        claimNotificationRepository.saveAndFlush(claimNotification);
        Long customerId = customer.getId();
        // Get all the claimNotificationList where customer equals to customerId
        defaultClaimNotificationShouldBeFound("customerId.equals=" + customerId);

        // Get all the claimNotificationList where customer equals to (customerId + 1)
        defaultClaimNotificationShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByAgentIsEqualToSomething() throws Exception {
        Agent agent;
        if (TestUtil.findAll(em, Agent.class).isEmpty()) {
            claimNotificationRepository.saveAndFlush(claimNotification);
            agent = AgentResourceIT.createEntity();
        } else {
            agent = TestUtil.findAll(em, Agent.class).get(0);
        }
        em.persist(agent);
        em.flush();
        claimNotification.setAgent(agent);
        claimNotificationRepository.saveAndFlush(claimNotification);
        Long agentId = agent.getId();
        // Get all the claimNotificationList where agent equals to agentId
        defaultClaimNotificationShouldBeFound("agentId.equals=" + agentId);

        // Get all the claimNotificationList where agent equals to (agentId + 1)
        defaultClaimNotificationShouldNotBeFound("agentId.equals=" + (agentId + 1));
    }

    @Test
    @Transactional
    void getAllClaimNotificationsByAdministratorIsEqualToSomething() throws Exception {
        Administrator administrator;
        if (TestUtil.findAll(em, Administrator.class).isEmpty()) {
            claimNotificationRepository.saveAndFlush(claimNotification);
            administrator = AdministratorResourceIT.createEntity();
        } else {
            administrator = TestUtil.findAll(em, Administrator.class).get(0);
        }
        em.persist(administrator);
        em.flush();
        claimNotification.setAdministrator(administrator);
        claimNotificationRepository.saveAndFlush(claimNotification);
        Long administratorId = administrator.getId();
        // Get all the claimNotificationList where administrator equals to administratorId
        defaultClaimNotificationShouldBeFound("administratorId.equals=" + administratorId);

        // Get all the claimNotificationList where administrator equals to (administratorId + 1)
        defaultClaimNotificationShouldNotBeFound("administratorId.equals=" + (administratorId + 1));
    }

    private void defaultClaimNotificationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultClaimNotificationShouldBeFound(shouldBeFound);
        defaultClaimNotificationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultClaimNotificationShouldBeFound(String filter) throws Exception {
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimNotification.getId().intValue())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].sentDate").value(hasItem(DEFAULT_SENT_DATE.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultClaimNotificationShouldNotBeFound(String filter) throws Exception {
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restClaimNotificationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingClaimNotification() throws Exception {
        // Get the claimNotification
        restClaimNotificationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingClaimNotification() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimNotification
        ClaimNotification updatedClaimNotification = claimNotificationRepository.findById(claimNotification.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedClaimNotification are not directly saved in db
        em.detach(updatedClaimNotification);
        updatedClaimNotification.message(UPDATED_MESSAGE).sentDate(UPDATED_SENT_DATE).type(UPDATED_TYPE);
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(updatedClaimNotification);

        restClaimNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimNotificationDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isOk());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedClaimNotificationToMatchAllProperties(updatedClaimNotification);
    }

    @Test
    @Transactional
    void putNonExistingClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimNotificationDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateClaimNotificationWithPatch() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimNotification using partial update
        ClaimNotification partialUpdatedClaimNotification = new ClaimNotification();
        partialUpdatedClaimNotification.setId(claimNotification.getId());

        partialUpdatedClaimNotification.sentDate(UPDATED_SENT_DATE).type(UPDATED_TYPE);

        restClaimNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimNotification.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimNotification))
            )
            .andExpect(status().isOk());

        // Validate the ClaimNotification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimNotificationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedClaimNotification, claimNotification),
            getPersistedClaimNotification(claimNotification)
        );
    }

    @Test
    @Transactional
    void fullUpdateClaimNotificationWithPatch() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimNotification using partial update
        ClaimNotification partialUpdatedClaimNotification = new ClaimNotification();
        partialUpdatedClaimNotification.setId(claimNotification.getId());

        partialUpdatedClaimNotification.message(UPDATED_MESSAGE).sentDate(UPDATED_SENT_DATE).type(UPDATED_TYPE);

        restClaimNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimNotification.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimNotification))
            )
            .andExpect(status().isOk());

        // Validate the ClaimNotification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimNotificationUpdatableFieldsEquals(
            partialUpdatedClaimNotification,
            getPersistedClaimNotification(partialUpdatedClaimNotification)
        );
    }

    @Test
    @Transactional
    void patchNonExistingClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, claimNotificationDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamClaimNotification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimNotification.setId(longCount.incrementAndGet());

        // Create the ClaimNotification
        ClaimNotificationDTO claimNotificationDTO = claimNotificationMapper.toDto(claimNotification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimNotificationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimNotificationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimNotification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteClaimNotification() throws Exception {
        // Initialize the database
        insertedClaimNotification = claimNotificationRepository.saveAndFlush(claimNotification);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the claimNotification
        restClaimNotificationMockMvc
            .perform(delete(ENTITY_API_URL_ID, claimNotification.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return claimNotificationRepository.count();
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

    protected ClaimNotification getPersistedClaimNotification(ClaimNotification claimNotification) {
        return claimNotificationRepository.findById(claimNotification.getId()).orElseThrow();
    }

    protected void assertPersistedClaimNotificationToMatchAllProperties(ClaimNotification expectedClaimNotification) {
        assertClaimNotificationAllPropertiesEquals(expectedClaimNotification, getPersistedClaimNotification(expectedClaimNotification));
    }

    protected void assertPersistedClaimNotificationToMatchUpdatableProperties(ClaimNotification expectedClaimNotification) {
        assertClaimNotificationAllUpdatablePropertiesEquals(
            expectedClaimNotification,
            getPersistedClaimNotification(expectedClaimNotification)
        );
    }
}
