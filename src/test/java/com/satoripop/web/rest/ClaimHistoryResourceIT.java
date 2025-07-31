package com.satoripop.web.rest;

import static com.satoripop.domain.ClaimHistoryAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.ClaimHistory;
import com.satoripop.domain.enumeration.ClaimStatus;
import com.satoripop.domain.enumeration.ClaimStatus;
import com.satoripop.repository.ClaimHistoryRepository;
import com.satoripop.service.dto.ClaimHistoryDTO;
import com.satoripop.service.mapper.ClaimHistoryMapper;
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
 * Integration tests for the {@link ClaimHistoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ClaimHistoryResourceIT {

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final ClaimStatus DEFAULT_OLD_STATUS = ClaimStatus.NEW;
    private static final ClaimStatus UPDATED_OLD_STATUS = ClaimStatus.IN_PROGRESS;

    private static final ClaimStatus DEFAULT_NEW_STATUS = ClaimStatus.NEW;
    private static final ClaimStatus UPDATED_NEW_STATUS = ClaimStatus.IN_PROGRESS;

    private static final String DEFAULT_COMMENT = "AAAAAAAAAA";
    private static final String UPDATED_COMMENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/claim-histories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ClaimHistoryRepository claimHistoryRepository;

    @Autowired
    private ClaimHistoryMapper claimHistoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restClaimHistoryMockMvc;

    private ClaimHistory claimHistory;

    private ClaimHistory insertedClaimHistory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimHistory createEntity() {
        return new ClaimHistory()
            .modificationDate(DEFAULT_MODIFICATION_DATE)
            .oldStatus(DEFAULT_OLD_STATUS)
            .newStatus(DEFAULT_NEW_STATUS)
            .comment(DEFAULT_COMMENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClaimHistory createUpdatedEntity() {
        return new ClaimHistory()
            .modificationDate(UPDATED_MODIFICATION_DATE)
            .oldStatus(UPDATED_OLD_STATUS)
            .newStatus(UPDATED_NEW_STATUS)
            .comment(UPDATED_COMMENT);
    }

    @BeforeEach
    void initTest() {
        claimHistory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedClaimHistory != null) {
            claimHistoryRepository.delete(insertedClaimHistory);
            insertedClaimHistory = null;
        }
    }

    @Test
    @Transactional
    void createClaimHistory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);
        var returnedClaimHistoryDTO = om.readValue(
            restClaimHistoryMockMvc
                .perform(
                    post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimHistoryDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ClaimHistoryDTO.class
        );

        // Validate the ClaimHistory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedClaimHistory = claimHistoryMapper.toEntity(returnedClaimHistoryDTO);
        assertClaimHistoryUpdatableFieldsEquals(returnedClaimHistory, getPersistedClaimHistory(returnedClaimHistory));

        insertedClaimHistory = returnedClaimHistory;
    }

    @Test
    @Transactional
    void createClaimHistoryWithExistingId() throws Exception {
        // Create the ClaimHistory with an existing ID
        claimHistory.setId(1L);
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restClaimHistoryMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkModificationDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimHistory.setModificationDate(null);

        // Create the ClaimHistory, which fails.
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        restClaimHistoryMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNewStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        claimHistory.setNewStatus(null);

        // Create the ClaimHistory, which fails.
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        restClaimHistoryMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllClaimHistories() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].oldStatus").value(hasItem(DEFAULT_OLD_STATUS.toString())))
            .andExpect(jsonPath("$.[*].newStatus").value(hasItem(DEFAULT_NEW_STATUS.toString())))
            .andExpect(jsonPath("$.[*].comment").value(hasItem(DEFAULT_COMMENT)));
    }

    @Test
    @Transactional
    void getClaimHistory() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get the claimHistory
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL_ID, claimHistory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(claimHistory.getId().intValue()))
            .andExpect(jsonPath("$.modificationDate").value(DEFAULT_MODIFICATION_DATE.toString()))
            .andExpect(jsonPath("$.oldStatus").value(DEFAULT_OLD_STATUS.toString()))
            .andExpect(jsonPath("$.newStatus").value(DEFAULT_NEW_STATUS.toString()))
            .andExpect(jsonPath("$.comment").value(DEFAULT_COMMENT));
    }

    @Test
    @Transactional
    void getClaimHistoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        Long id = claimHistory.getId();

        defaultClaimHistoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultClaimHistoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultClaimHistoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByModificationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where modificationDate equals to
        defaultClaimHistoryFiltering(
            "modificationDate.equals=" + DEFAULT_MODIFICATION_DATE,
            "modificationDate.equals=" + UPDATED_MODIFICATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByModificationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where modificationDate in
        defaultClaimHistoryFiltering(
            "modificationDate.in=" + DEFAULT_MODIFICATION_DATE + "," + UPDATED_MODIFICATION_DATE,
            "modificationDate.in=" + UPDATED_MODIFICATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByModificationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where modificationDate is not null
        defaultClaimHistoryFiltering("modificationDate.specified=true", "modificationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByOldStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where oldStatus equals to
        defaultClaimHistoryFiltering("oldStatus.equals=" + DEFAULT_OLD_STATUS, "oldStatus.equals=" + UPDATED_OLD_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByOldStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where oldStatus in
        defaultClaimHistoryFiltering("oldStatus.in=" + DEFAULT_OLD_STATUS + "," + UPDATED_OLD_STATUS, "oldStatus.in=" + UPDATED_OLD_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByOldStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where oldStatus is not null
        defaultClaimHistoryFiltering("oldStatus.specified=true", "oldStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByNewStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where newStatus equals to
        defaultClaimHistoryFiltering("newStatus.equals=" + DEFAULT_NEW_STATUS, "newStatus.equals=" + UPDATED_NEW_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByNewStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where newStatus in
        defaultClaimHistoryFiltering("newStatus.in=" + DEFAULT_NEW_STATUS + "," + UPDATED_NEW_STATUS, "newStatus.in=" + UPDATED_NEW_STATUS);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByNewStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where newStatus is not null
        defaultClaimHistoryFiltering("newStatus.specified=true", "newStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByCommentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where comment equals to
        defaultClaimHistoryFiltering("comment.equals=" + DEFAULT_COMMENT, "comment.equals=" + UPDATED_COMMENT);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByCommentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where comment in
        defaultClaimHistoryFiltering("comment.in=" + DEFAULT_COMMENT + "," + UPDATED_COMMENT, "comment.in=" + UPDATED_COMMENT);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByCommentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where comment is not null
        defaultClaimHistoryFiltering("comment.specified=true", "comment.specified=false");
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByCommentContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where comment contains
        defaultClaimHistoryFiltering("comment.contains=" + DEFAULT_COMMENT, "comment.contains=" + UPDATED_COMMENT);
    }

    @Test
    @Transactional
    void getAllClaimHistoriesByCommentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        // Get all the claimHistoryList where comment does not contain
        defaultClaimHistoryFiltering("comment.doesNotContain=" + UPDATED_COMMENT, "comment.doesNotContain=" + DEFAULT_COMMENT);
    }

    private void defaultClaimHistoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultClaimHistoryShouldBeFound(shouldBeFound);
        defaultClaimHistoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultClaimHistoryShouldBeFound(String filter) throws Exception {
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(claimHistory.getId().intValue())))
            .andExpect(jsonPath("$.[*].modificationDate").value(hasItem(DEFAULT_MODIFICATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].oldStatus").value(hasItem(DEFAULT_OLD_STATUS.toString())))
            .andExpect(jsonPath("$.[*].newStatus").value(hasItem(DEFAULT_NEW_STATUS.toString())))
            .andExpect(jsonPath("$.[*].comment").value(hasItem(DEFAULT_COMMENT)));

        // Check, that the count call also returns 1
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultClaimHistoryShouldNotBeFound(String filter) throws Exception {
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restClaimHistoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingClaimHistory() throws Exception {
        // Get the claimHistory
        restClaimHistoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingClaimHistory() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimHistory
        ClaimHistory updatedClaimHistory = claimHistoryRepository.findById(claimHistory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedClaimHistory are not directly saved in db
        em.detach(updatedClaimHistory);
        updatedClaimHistory
            .modificationDate(UPDATED_MODIFICATION_DATE)
            .oldStatus(UPDATED_OLD_STATUS)
            .newStatus(UPDATED_NEW_STATUS)
            .comment(UPDATED_COMMENT);
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(updatedClaimHistory);

        restClaimHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimHistoryDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedClaimHistoryToMatchAllProperties(updatedClaimHistory);
    }

    @Test
    @Transactional
    void putNonExistingClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, claimHistoryDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateClaimHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimHistory using partial update
        ClaimHistory partialUpdatedClaimHistory = new ClaimHistory();
        partialUpdatedClaimHistory.setId(claimHistory.getId());

        partialUpdatedClaimHistory.comment(UPDATED_COMMENT);

        restClaimHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimHistory.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimHistory))
            )
            .andExpect(status().isOk());

        // Validate the ClaimHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimHistoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedClaimHistory, claimHistory),
            getPersistedClaimHistory(claimHistory)
        );
    }

    @Test
    @Transactional
    void fullUpdateClaimHistoryWithPatch() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the claimHistory using partial update
        ClaimHistory partialUpdatedClaimHistory = new ClaimHistory();
        partialUpdatedClaimHistory.setId(claimHistory.getId());

        partialUpdatedClaimHistory
            .modificationDate(UPDATED_MODIFICATION_DATE)
            .oldStatus(UPDATED_OLD_STATUS)
            .newStatus(UPDATED_NEW_STATUS)
            .comment(UPDATED_COMMENT);

        restClaimHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClaimHistory.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClaimHistory))
            )
            .andExpect(status().isOk());

        // Validate the ClaimHistory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClaimHistoryUpdatableFieldsEquals(partialUpdatedClaimHistory, getPersistedClaimHistory(partialUpdatedClaimHistory));
    }

    @Test
    @Transactional
    void patchNonExistingClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, claimHistoryDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamClaimHistory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        claimHistory.setId(longCount.incrementAndGet());

        // Create the ClaimHistory
        ClaimHistoryDTO claimHistoryDTO = claimHistoryMapper.toDto(claimHistory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClaimHistoryMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(claimHistoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClaimHistory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteClaimHistory() throws Exception {
        // Initialize the database
        insertedClaimHistory = claimHistoryRepository.saveAndFlush(claimHistory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the claimHistory
        restClaimHistoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, claimHistory.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return claimHistoryRepository.count();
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

    protected ClaimHistory getPersistedClaimHistory(ClaimHistory claimHistory) {
        return claimHistoryRepository.findById(claimHistory.getId()).orElseThrow();
    }

    protected void assertPersistedClaimHistoryToMatchAllProperties(ClaimHistory expectedClaimHistory) {
        assertClaimHistoryAllPropertiesEquals(expectedClaimHistory, getPersistedClaimHistory(expectedClaimHistory));
    }

    protected void assertPersistedClaimHistoryToMatchUpdatableProperties(ClaimHistory expectedClaimHistory) {
        assertClaimHistoryAllUpdatablePropertiesEquals(expectedClaimHistory, getPersistedClaimHistory(expectedClaimHistory));
    }
}
