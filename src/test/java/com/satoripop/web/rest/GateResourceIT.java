package com.satoripop.web.rest;

import static com.satoripop.domain.GateAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.Gate;
import com.satoripop.domain.WorkflowInstance;
import com.satoripop.repository.GateRepository;
import com.satoripop.service.dto.GateDTO;
import com.satoripop.service.mapper.GateMapper;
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
 * Integration tests for the {@link GateResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class GateResourceIT {

    private static final String DEFAULT_CONDITION = "AAAAAAAAAA";
    private static final String UPDATED_CONDITION = "BBBBBBBBBB";

    private static final String DEFAULT_ACTION_SI_VRAI = "AAAAAAAAAA";
    private static final String UPDATED_ACTION_SI_VRAI = "BBBBBBBBBB";

    private static final String DEFAULT_ACTION_SI_FAUX = "AAAAAAAAAA";
    private static final String UPDATED_ACTION_SI_FAUX = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/gates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private GateRepository gateRepository;

    @Autowired
    private GateMapper gateMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restGateMockMvc;

    private Gate gate;

    private Gate insertedGate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Gate createEntity() {
        return new Gate().condition(DEFAULT_CONDITION).actionSiVrai(DEFAULT_ACTION_SI_VRAI).actionSiFaux(DEFAULT_ACTION_SI_FAUX);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Gate createUpdatedEntity() {
        return new Gate().condition(UPDATED_CONDITION).actionSiVrai(UPDATED_ACTION_SI_VRAI).actionSiFaux(UPDATED_ACTION_SI_FAUX);
    }

    @BeforeEach
    void initTest() {
        gate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedGate != null) {
            gateRepository.delete(insertedGate);
            insertedGate = null;
        }
    }

    @Test
    @Transactional
    void createGate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);
        var returnedGateDTO = om.readValue(
            restGateMockMvc
                .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            GateDTO.class
        );

        // Validate the Gate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedGate = gateMapper.toEntity(returnedGateDTO);
        assertGateUpdatableFieldsEquals(returnedGate, getPersistedGate(returnedGate));

        insertedGate = returnedGate;
    }

    @Test
    @Transactional
    void createGateWithExistingId() throws Exception {
        // Create the Gate with an existing ID
        gate.setId(1L);
        GateDTO gateDTO = gateMapper.toDto(gate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restGateMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkConditionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        gate.setCondition(null);

        // Create the Gate, which fails.
        GateDTO gateDTO = gateMapper.toDto(gate);

        restGateMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActionSiVraiIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        gate.setActionSiVrai(null);

        // Create the Gate, which fails.
        GateDTO gateDTO = gateMapper.toDto(gate);

        restGateMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActionSiFauxIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        gate.setActionSiFaux(null);

        // Create the Gate, which fails.
        GateDTO gateDTO = gateMapper.toDto(gate);

        restGateMockMvc
            .perform(post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllGates() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList
        restGateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(gate.getId().intValue())))
            .andExpect(jsonPath("$.[*].condition").value(hasItem(DEFAULT_CONDITION)))
            .andExpect(jsonPath("$.[*].actionSiVrai").value(hasItem(DEFAULT_ACTION_SI_VRAI)))
            .andExpect(jsonPath("$.[*].actionSiFaux").value(hasItem(DEFAULT_ACTION_SI_FAUX)));
    }

    @Test
    @Transactional
    void getGate() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get the gate
        restGateMockMvc
            .perform(get(ENTITY_API_URL_ID, gate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(gate.getId().intValue()))
            .andExpect(jsonPath("$.condition").value(DEFAULT_CONDITION))
            .andExpect(jsonPath("$.actionSiVrai").value(DEFAULT_ACTION_SI_VRAI))
            .andExpect(jsonPath("$.actionSiFaux").value(DEFAULT_ACTION_SI_FAUX));
    }

    @Test
    @Transactional
    void getGatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        Long id = gate.getId();

        defaultGateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultGateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultGateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllGatesByConditionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where condition equals to
        defaultGateFiltering("condition.equals=" + DEFAULT_CONDITION, "condition.equals=" + UPDATED_CONDITION);
    }

    @Test
    @Transactional
    void getAllGatesByConditionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where condition in
        defaultGateFiltering("condition.in=" + DEFAULT_CONDITION + "," + UPDATED_CONDITION, "condition.in=" + UPDATED_CONDITION);
    }

    @Test
    @Transactional
    void getAllGatesByConditionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where condition is not null
        defaultGateFiltering("condition.specified=true", "condition.specified=false");
    }

    @Test
    @Transactional
    void getAllGatesByConditionContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where condition contains
        defaultGateFiltering("condition.contains=" + DEFAULT_CONDITION, "condition.contains=" + UPDATED_CONDITION);
    }

    @Test
    @Transactional
    void getAllGatesByConditionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where condition does not contain
        defaultGateFiltering("condition.doesNotContain=" + UPDATED_CONDITION, "condition.doesNotContain=" + DEFAULT_CONDITION);
    }

    @Test
    @Transactional
    void getAllGatesByActionSiVraiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiVrai equals to
        defaultGateFiltering("actionSiVrai.equals=" + DEFAULT_ACTION_SI_VRAI, "actionSiVrai.equals=" + UPDATED_ACTION_SI_VRAI);
    }

    @Test
    @Transactional
    void getAllGatesByActionSiVraiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiVrai in
        defaultGateFiltering(
            "actionSiVrai.in=" + DEFAULT_ACTION_SI_VRAI + "," + UPDATED_ACTION_SI_VRAI,
            "actionSiVrai.in=" + UPDATED_ACTION_SI_VRAI
        );
    }

    @Test
    @Transactional
    void getAllGatesByActionSiVraiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiVrai is not null
        defaultGateFiltering("actionSiVrai.specified=true", "actionSiVrai.specified=false");
    }

    @Test
    @Transactional
    void getAllGatesByActionSiVraiContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiVrai contains
        defaultGateFiltering("actionSiVrai.contains=" + DEFAULT_ACTION_SI_VRAI, "actionSiVrai.contains=" + UPDATED_ACTION_SI_VRAI);
    }

    @Test
    @Transactional
    void getAllGatesByActionSiVraiNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiVrai does not contain
        defaultGateFiltering(
            "actionSiVrai.doesNotContain=" + UPDATED_ACTION_SI_VRAI,
            "actionSiVrai.doesNotContain=" + DEFAULT_ACTION_SI_VRAI
        );
    }

    @Test
    @Transactional
    void getAllGatesByActionSiFauxIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiFaux equals to
        defaultGateFiltering("actionSiFaux.equals=" + DEFAULT_ACTION_SI_FAUX, "actionSiFaux.equals=" + UPDATED_ACTION_SI_FAUX);
    }

    @Test
    @Transactional
    void getAllGatesByActionSiFauxIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiFaux in
        defaultGateFiltering(
            "actionSiFaux.in=" + DEFAULT_ACTION_SI_FAUX + "," + UPDATED_ACTION_SI_FAUX,
            "actionSiFaux.in=" + UPDATED_ACTION_SI_FAUX
        );
    }

    @Test
    @Transactional
    void getAllGatesByActionSiFauxIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiFaux is not null
        defaultGateFiltering("actionSiFaux.specified=true", "actionSiFaux.specified=false");
    }

    @Test
    @Transactional
    void getAllGatesByActionSiFauxContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiFaux contains
        defaultGateFiltering("actionSiFaux.contains=" + DEFAULT_ACTION_SI_FAUX, "actionSiFaux.contains=" + UPDATED_ACTION_SI_FAUX);
    }

    @Test
    @Transactional
    void getAllGatesByActionSiFauxNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        // Get all the gateList where actionSiFaux does not contain
        defaultGateFiltering(
            "actionSiFaux.doesNotContain=" + UPDATED_ACTION_SI_FAUX,
            "actionSiFaux.doesNotContain=" + DEFAULT_ACTION_SI_FAUX
        );
    }

    @Test
    @Transactional
    void getAllGatesByWorkflowInstanceIsEqualToSomething() throws Exception {
        WorkflowInstance workflowInstance;
        if (TestUtil.findAll(em, WorkflowInstance.class).isEmpty()) {
            gateRepository.saveAndFlush(gate);
            workflowInstance = WorkflowInstanceResourceIT.createEntity();
        } else {
            workflowInstance = TestUtil.findAll(em, WorkflowInstance.class).get(0);
        }
        em.persist(workflowInstance);
        em.flush();
        gate.setWorkflowInstance(workflowInstance);
        gateRepository.saveAndFlush(gate);
        Long workflowInstanceId = workflowInstance.getId();
        // Get all the gateList where workflowInstance equals to workflowInstanceId
        defaultGateShouldBeFound("workflowInstanceId.equals=" + workflowInstanceId);

        // Get all the gateList where workflowInstance equals to (workflowInstanceId + 1)
        defaultGateShouldNotBeFound("workflowInstanceId.equals=" + (workflowInstanceId + 1));
    }

    private void defaultGateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultGateShouldBeFound(shouldBeFound);
        defaultGateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultGateShouldBeFound(String filter) throws Exception {
        restGateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(gate.getId().intValue())))
            .andExpect(jsonPath("$.[*].condition").value(hasItem(DEFAULT_CONDITION)))
            .andExpect(jsonPath("$.[*].actionSiVrai").value(hasItem(DEFAULT_ACTION_SI_VRAI)))
            .andExpect(jsonPath("$.[*].actionSiFaux").value(hasItem(DEFAULT_ACTION_SI_FAUX)));

        // Check, that the count call also returns 1
        restGateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultGateShouldNotBeFound(String filter) throws Exception {
        restGateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restGateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingGate() throws Exception {
        // Get the gate
        restGateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingGate() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the gate
        Gate updatedGate = gateRepository.findById(gate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedGate are not directly saved in db
        em.detach(updatedGate);
        updatedGate.condition(UPDATED_CONDITION).actionSiVrai(UPDATED_ACTION_SI_VRAI).actionSiFaux(UPDATED_ACTION_SI_FAUX);
        GateDTO gateDTO = gateMapper.toDto(updatedGate);

        restGateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, gateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(gateDTO))
            )
            .andExpect(status().isOk());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedGateToMatchAllProperties(updatedGate);
    }

    @Test
    @Transactional
    void putNonExistingGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, gateDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(gateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(gateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateGateWithPatch() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the gate using partial update
        Gate partialUpdatedGate = new Gate();
        partialUpdatedGate.setId(gate.getId());

        partialUpdatedGate.condition(UPDATED_CONDITION);

        restGateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGate))
            )
            .andExpect(status().isOk());

        // Validate the Gate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGateUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedGate, gate), getPersistedGate(gate));
    }

    @Test
    @Transactional
    void fullUpdateGateWithPatch() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the gate using partial update
        Gate partialUpdatedGate = new Gate();
        partialUpdatedGate.setId(gate.getId());

        partialUpdatedGate.condition(UPDATED_CONDITION).actionSiVrai(UPDATED_ACTION_SI_VRAI).actionSiFaux(UPDATED_ACTION_SI_FAUX);

        restGateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGate.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGate))
            )
            .andExpect(status().isOk());

        // Validate the Gate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGateUpdatableFieldsEquals(partialUpdatedGate, getPersistedGate(partialUpdatedGate));
    }

    @Test
    @Transactional
    void patchNonExistingGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, gateDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(gateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(gateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamGate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        gate.setId(longCount.incrementAndGet());

        // Create the Gate
        GateDTO gateDTO = gateMapper.toDto(gate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGateMockMvc
            .perform(patch(ENTITY_API_URL).with(csrf()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(gateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Gate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteGate() throws Exception {
        // Initialize the database
        insertedGate = gateRepository.saveAndFlush(gate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the gate
        restGateMockMvc
            .perform(delete(ENTITY_API_URL_ID, gate.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return gateRepository.count();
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

    protected Gate getPersistedGate(Gate gate) {
        return gateRepository.findById(gate.getId()).orElseThrow();
    }

    protected void assertPersistedGateToMatchAllProperties(Gate expectedGate) {
        assertGateAllPropertiesEquals(expectedGate, getPersistedGate(expectedGate));
    }

    protected void assertPersistedGateToMatchUpdatableProperties(Gate expectedGate) {
        assertGateAllUpdatablePropertiesEquals(expectedGate, getPersistedGate(expectedGate));
    }
}
