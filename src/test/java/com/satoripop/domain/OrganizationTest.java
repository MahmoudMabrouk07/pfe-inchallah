package com.satoripop.domain;

import static com.satoripop.domain.AdministratorTestSamples.*;
import static com.satoripop.domain.AgentTestSamples.*;
import static com.satoripop.domain.CustomerTestSamples.*;
import static com.satoripop.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class OrganizationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Organization.class);
        Organization organization1 = getOrganizationSample1();
        Organization organization2 = new Organization();
        assertThat(organization1).isNotEqualTo(organization2);

        organization2.setId(organization1.getId());
        assertThat(organization1).isEqualTo(organization2);

        organization2 = getOrganizationSample2();
        assertThat(organization1).isNotEqualTo(organization2);
    }

    @Test
    void customerTest() {
        Organization organization = getOrganizationRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        organization.addCustomer(customerBack);
        assertThat(organization.getCustomers()).containsOnly(customerBack);
        assertThat(customerBack.getOrganization()).isEqualTo(organization);

        organization.removeCustomer(customerBack);
        assertThat(organization.getCustomers()).doesNotContain(customerBack);
        assertThat(customerBack.getOrganization()).isNull();

        organization.customers(new HashSet<>(Set.of(customerBack)));
        assertThat(organization.getCustomers()).containsOnly(customerBack);
        assertThat(customerBack.getOrganization()).isEqualTo(organization);

        organization.setCustomers(new HashSet<>());
        assertThat(organization.getCustomers()).doesNotContain(customerBack);
        assertThat(customerBack.getOrganization()).isNull();
    }

    @Test
    void agentTest() {
        Organization organization = getOrganizationRandomSampleGenerator();
        Agent agentBack = getAgentRandomSampleGenerator();

        organization.addAgent(agentBack);
        assertThat(organization.getAgents()).containsOnly(agentBack);
        assertThat(agentBack.getOrganization()).isEqualTo(organization);

        organization.removeAgent(agentBack);
        assertThat(organization.getAgents()).doesNotContain(agentBack);
        assertThat(agentBack.getOrganization()).isNull();

        organization.agents(new HashSet<>(Set.of(agentBack)));
        assertThat(organization.getAgents()).containsOnly(agentBack);
        assertThat(agentBack.getOrganization()).isEqualTo(organization);

        organization.setAgents(new HashSet<>());
        assertThat(organization.getAgents()).doesNotContain(agentBack);
        assertThat(agentBack.getOrganization()).isNull();
    }

    @Test
    void administratorTest() {
        Organization organization = getOrganizationRandomSampleGenerator();
        Administrator administratorBack = getAdministratorRandomSampleGenerator();

        organization.addAdministrator(administratorBack);
        assertThat(organization.getAdministrators()).containsOnly(administratorBack);
        assertThat(administratorBack.getOrganization()).isEqualTo(organization);

        organization.removeAdministrator(administratorBack);
        assertThat(organization.getAdministrators()).doesNotContain(administratorBack);
        assertThat(administratorBack.getOrganization()).isNull();

        organization.administrators(new HashSet<>(Set.of(administratorBack)));
        assertThat(organization.getAdministrators()).containsOnly(administratorBack);
        assertThat(administratorBack.getOrganization()).isEqualTo(organization);

        organization.setAdministrators(new HashSet<>());
        assertThat(organization.getAdministrators()).doesNotContain(administratorBack);
        assertThat(administratorBack.getOrganization()).isNull();
    }
}
