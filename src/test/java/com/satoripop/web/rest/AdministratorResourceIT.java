package com.satoripop.web.rest;

import static com.satoripop.domain.AdministratorAsserts.*;
import static com.satoripop.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.satoripop.IntegrationTest;
import com.satoripop.domain.Administrator;
import com.satoripop.domain.Organization;
import com.satoripop.domain.User;
import com.satoripop.repository.AdministratorRepository;
import com.satoripop.repository.UserRepository;
import com.satoripop.service.AdministratorService;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.mapper.AdministratorMapper;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link AdministratorResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class AdministratorResourceIT {

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_PASSWORD = "AAAAAAAAAA";
    private static final String UPDATED_PASSWORD = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_PHONE_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/administrators";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AdministratorRepository administratorRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private AdministratorRepository administratorRepositoryMock;

    @Autowired
    private AdministratorMapper administratorMapper;

    @Mock
    private AdministratorService administratorServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAdministratorMockMvc;

    private Administrator administrator;

    private Administrator insertedAdministrator;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Administrator createEntity() {
        return new Administrator()
            .firstName(DEFAULT_FIRST_NAME)
            .lastName(DEFAULT_LAST_NAME)
            .email(DEFAULT_EMAIL)
            .password(DEFAULT_PASSWORD)
            .phoneNumber(DEFAULT_PHONE_NUMBER)
            .department(DEFAULT_DEPARTMENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Administrator createUpdatedEntity() {
        return new Administrator()
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .email(UPDATED_EMAIL)
            .password(UPDATED_PASSWORD)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .department(UPDATED_DEPARTMENT);
    }

    @BeforeEach
    void initTest() {
        administrator = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAdministrator != null) {
            administratorRepository.delete(insertedAdministrator);
            insertedAdministrator = null;
        }
        userRepository.deleteAll();
    }

    @Test
    @Transactional
    void createAdministrator() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);
        var returnedAdministratorDTO = om.readValue(
            restAdministratorMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(administratorDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AdministratorDTO.class
        );

        // Validate the Administrator in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAdministrator = administratorMapper.toEntity(returnedAdministratorDTO);
        assertAdministratorUpdatableFieldsEquals(returnedAdministrator, getPersistedAdministrator(returnedAdministrator));

        insertedAdministrator = returnedAdministrator;
    }

    @Test
    @Transactional
    void createAdministratorWithExistingId() throws Exception {
        // Create the Administrator with an existing ID
        administrator.setId(1L);
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFirstNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        administrator.setFirstName(null);

        // Create the Administrator, which fails.
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLastNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        administrator.setLastName(null);

        // Create the Administrator, which fails.
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmailIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        administrator.setEmail(null);

        // Create the Administrator, which fails.
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPasswordIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        administrator.setPassword(null);

        // Create the Administrator, which fails.
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDepartmentIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        administrator.setDepartment(null);

        // Create the Administrator, which fails.
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        restAdministratorMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAdministrators() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(administrator.getId().intValue())))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].password").value(hasItem(DEFAULT_PASSWORD)))
            .andExpect(jsonPath("$.[*].phoneNumber").value(hasItem(DEFAULT_PHONE_NUMBER)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAdministratorsWithEagerRelationshipsIsEnabled() throws Exception {
        when(administratorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAdministratorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(administratorServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAdministratorsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(administratorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAdministratorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(administratorRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAdministrator() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get the administrator
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL_ID, administrator.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(administrator.getId().intValue()))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.password").value(DEFAULT_PASSWORD))
            .andExpect(jsonPath("$.phoneNumber").value(DEFAULT_PHONE_NUMBER))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT));
    }

    @Test
    @Transactional
    void getAdministratorsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        Long id = administrator.getId();

        defaultAdministratorFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAdministratorFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAdministratorFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAdministratorsByFirstNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where firstName equals to
        defaultAdministratorFiltering("firstName.equals=" + DEFAULT_FIRST_NAME, "firstName.equals=" + UPDATED_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByFirstNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where firstName in
        defaultAdministratorFiltering(
            "firstName.in=" + DEFAULT_FIRST_NAME + "," + UPDATED_FIRST_NAME,
            "firstName.in=" + UPDATED_FIRST_NAME
        );
    }

    @Test
    @Transactional
    void getAllAdministratorsByFirstNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where firstName is not null
        defaultAdministratorFiltering("firstName.specified=true", "firstName.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByFirstNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where firstName contains
        defaultAdministratorFiltering("firstName.contains=" + DEFAULT_FIRST_NAME, "firstName.contains=" + UPDATED_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByFirstNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where firstName does not contain
        defaultAdministratorFiltering("firstName.doesNotContain=" + UPDATED_FIRST_NAME, "firstName.doesNotContain=" + DEFAULT_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByLastNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where lastName equals to
        defaultAdministratorFiltering("lastName.equals=" + DEFAULT_LAST_NAME, "lastName.equals=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByLastNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where lastName in
        defaultAdministratorFiltering("lastName.in=" + DEFAULT_LAST_NAME + "," + UPDATED_LAST_NAME, "lastName.in=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByLastNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where lastName is not null
        defaultAdministratorFiltering("lastName.specified=true", "lastName.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByLastNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where lastName contains
        defaultAdministratorFiltering("lastName.contains=" + DEFAULT_LAST_NAME, "lastName.contains=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByLastNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where lastName does not contain
        defaultAdministratorFiltering("lastName.doesNotContain=" + UPDATED_LAST_NAME, "lastName.doesNotContain=" + DEFAULT_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllAdministratorsByEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where email equals to
        defaultAdministratorFiltering("email.equals=" + DEFAULT_EMAIL, "email.equals=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAdministratorsByEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where email in
        defaultAdministratorFiltering("email.in=" + DEFAULT_EMAIL + "," + UPDATED_EMAIL, "email.in=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAdministratorsByEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where email is not null
        defaultAdministratorFiltering("email.specified=true", "email.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where email contains
        defaultAdministratorFiltering("email.contains=" + DEFAULT_EMAIL, "email.contains=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAdministratorsByEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where email does not contain
        defaultAdministratorFiltering("email.doesNotContain=" + UPDATED_EMAIL, "email.doesNotContain=" + DEFAULT_EMAIL);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPasswordIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where password equals to
        defaultAdministratorFiltering("password.equals=" + DEFAULT_PASSWORD, "password.equals=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPasswordIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where password in
        defaultAdministratorFiltering("password.in=" + DEFAULT_PASSWORD + "," + UPDATED_PASSWORD, "password.in=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPasswordIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where password is not null
        defaultAdministratorFiltering("password.specified=true", "password.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByPasswordContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where password contains
        defaultAdministratorFiltering("password.contains=" + DEFAULT_PASSWORD, "password.contains=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPasswordNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where password does not contain
        defaultAdministratorFiltering("password.doesNotContain=" + UPDATED_PASSWORD, "password.doesNotContain=" + DEFAULT_PASSWORD);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPhoneNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where phoneNumber equals to
        defaultAdministratorFiltering("phoneNumber.equals=" + DEFAULT_PHONE_NUMBER, "phoneNumber.equals=" + UPDATED_PHONE_NUMBER);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPhoneNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where phoneNumber in
        defaultAdministratorFiltering(
            "phoneNumber.in=" + DEFAULT_PHONE_NUMBER + "," + UPDATED_PHONE_NUMBER,
            "phoneNumber.in=" + UPDATED_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAdministratorsByPhoneNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where phoneNumber is not null
        defaultAdministratorFiltering("phoneNumber.specified=true", "phoneNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByPhoneNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where phoneNumber contains
        defaultAdministratorFiltering("phoneNumber.contains=" + DEFAULT_PHONE_NUMBER, "phoneNumber.contains=" + UPDATED_PHONE_NUMBER);
    }

    @Test
    @Transactional
    void getAllAdministratorsByPhoneNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where phoneNumber does not contain
        defaultAdministratorFiltering(
            "phoneNumber.doesNotContain=" + UPDATED_PHONE_NUMBER,
            "phoneNumber.doesNotContain=" + DEFAULT_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllAdministratorsByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where department equals to
        defaultAdministratorFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllAdministratorsByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where department in
        defaultAdministratorFiltering(
            "department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT,
            "department.in=" + UPDATED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllAdministratorsByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where department is not null
        defaultAdministratorFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllAdministratorsByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where department contains
        defaultAdministratorFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllAdministratorsByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        // Get all the administratorList where department does not contain
        defaultAdministratorFiltering("department.doesNotContain=" + UPDATED_DEPARTMENT, "department.doesNotContain=" + DEFAULT_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllAdministratorsByUserIsEqualToSomething() throws Exception {
        User user;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            administratorRepository.saveAndFlush(administrator);
            user = UserResourceIT.createEntity();
        } else {
            user = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(user);
        em.flush();
        administrator.setUser(user);
        administratorRepository.saveAndFlush(administrator);
        String userId = user.getId();
        // Get all the administratorList where user equals to userId
        defaultAdministratorShouldBeFound("userId.equals=" + userId);

        // Get all the administratorList where user equals to "invalid-id"
        defaultAdministratorShouldNotBeFound("userId.equals=" + "invalid-id");
    }

    @Test
    @Transactional
    void getAllAdministratorsByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            administratorRepository.saveAndFlush(administrator);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).get(0);
        }
        em.persist(organization);
        em.flush();
        administrator.setOrganization(organization);
        administratorRepository.saveAndFlush(administrator);
        Long organizationId = organization.getId();
        // Get all the administratorList where organization equals to organizationId
        defaultAdministratorShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the administratorList where organization equals to (organizationId + 1)
        defaultAdministratorShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultAdministratorFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAdministratorShouldBeFound(shouldBeFound);
        defaultAdministratorShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAdministratorShouldBeFound(String filter) throws Exception {
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(administrator.getId().intValue())))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].password").value(hasItem(DEFAULT_PASSWORD)))
            .andExpect(jsonPath("$.[*].phoneNumber").value(hasItem(DEFAULT_PHONE_NUMBER)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)));

        // Check, that the count call also returns 1
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAdministratorShouldNotBeFound(String filter) throws Exception {
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAdministratorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAdministrator() throws Exception {
        // Get the administrator
        restAdministratorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAdministrator() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the administrator
        Administrator updatedAdministrator = administratorRepository.findById(administrator.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAdministrator are not directly saved in db
        em.detach(updatedAdministrator);
        updatedAdministrator
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .email(UPDATED_EMAIL)
            .password(UPDATED_PASSWORD)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .department(UPDATED_DEPARTMENT);
        AdministratorDTO administratorDTO = administratorMapper.toDto(updatedAdministrator);

        restAdministratorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, administratorDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isOk());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAdministratorToMatchAllProperties(updatedAdministrator);
    }

    @Test
    @Transactional
    void putNonExistingAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, administratorDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAdministratorWithPatch() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the administrator using partial update
        Administrator partialUpdatedAdministrator = new Administrator();
        partialUpdatedAdministrator.setId(administrator.getId());

        partialUpdatedAdministrator.password(UPDATED_PASSWORD).department(UPDATED_DEPARTMENT);

        restAdministratorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAdministrator.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAdministrator))
            )
            .andExpect(status().isOk());

        // Validate the Administrator in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAdministratorUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAdministrator, administrator),
            getPersistedAdministrator(administrator)
        );
    }

    @Test
    @Transactional
    void fullUpdateAdministratorWithPatch() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the administrator using partial update
        Administrator partialUpdatedAdministrator = new Administrator();
        partialUpdatedAdministrator.setId(administrator.getId());

        partialUpdatedAdministrator
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .email(UPDATED_EMAIL)
            .password(UPDATED_PASSWORD)
            .phoneNumber(UPDATED_PHONE_NUMBER)
            .department(UPDATED_DEPARTMENT);

        restAdministratorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAdministrator.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAdministrator))
            )
            .andExpect(status().isOk());

        // Validate the Administrator in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAdministratorUpdatableFieldsEquals(partialUpdatedAdministrator, getPersistedAdministrator(partialUpdatedAdministrator));
    }

    @Test
    @Transactional
    void patchNonExistingAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, administratorDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAdministrator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        administrator.setId(longCount.incrementAndGet());

        // Create the Administrator
        AdministratorDTO administratorDTO = administratorMapper.toDto(administrator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAdministratorMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(administratorDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Administrator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAdministrator() throws Exception {
        // Initialize the database
        insertedAdministrator = administratorRepository.saveAndFlush(administrator);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the administrator
        restAdministratorMockMvc
            .perform(delete(ENTITY_API_URL_ID, administrator.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return administratorRepository.count();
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

    protected Administrator getPersistedAdministrator(Administrator administrator) {
        return administratorRepository.findById(administrator.getId()).orElseThrow();
    }

    protected void assertPersistedAdministratorToMatchAllProperties(Administrator expectedAdministrator) {
        assertAdministratorAllPropertiesEquals(expectedAdministrator, getPersistedAdministrator(expectedAdministrator));
    }

    protected void assertPersistedAdministratorToMatchUpdatableProperties(Administrator expectedAdministrator) {
        assertAdministratorAllUpdatablePropertiesEquals(expectedAdministrator, getPersistedAdministrator(expectedAdministrator));
    }
}
