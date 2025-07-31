package com.satoripop.domain;

import static com.satoripop.domain.AdministratorTestSamples.*;
import static com.satoripop.domain.AgentTestSamples.*;
import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.ClaimTemplateTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.CustomerTestSamples.*;
import static com.satoripop.domain.DocumentTestSamples.*;
import static com.satoripop.domain.ModelAITestSamples.*;
import static com.satoripop.domain.WorkflowInstanceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClaimTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Claim.class);
        Claim claim1 = getClaimSample1();
        Claim claim2 = new Claim();
        assertThat(claim1).isNotEqualTo(claim2);

        claim2.setId(claim1.getId());
        assertThat(claim1).isEqualTo(claim2);

        claim2 = getClaimSample2();
        assertThat(claim1).isNotEqualTo(claim2);
    }

    @Test
    void claimTemplateTest() {
        Claim claim = getClaimRandomSampleGenerator();
        ClaimTemplate claimTemplateBack = getClaimTemplateRandomSampleGenerator();

        claim.setClaimTemplate(claimTemplateBack);
        assertThat(claim.getClaimTemplate()).isEqualTo(claimTemplateBack);

        claim.claimTemplate(null);
        assertThat(claim.getClaimTemplate()).isNull();
    }

    @Test
    void documentTest() {
        Claim claim = getClaimRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        claim.addDocument(documentBack);
        assertThat(claim.getDocuments()).containsOnly(documentBack);
        assertThat(documentBack.getClaim()).isEqualTo(claim);

        claim.removeDocument(documentBack);
        assertThat(claim.getDocuments()).doesNotContain(documentBack);
        assertThat(documentBack.getClaim()).isNull();

        claim.documents(new HashSet<>(Set.of(documentBack)));
        assertThat(claim.getDocuments()).containsOnly(documentBack);
        assertThat(documentBack.getClaim()).isEqualTo(claim);

        claim.setDocuments(new HashSet<>());
        assertThat(claim.getDocuments()).doesNotContain(documentBack);
        assertThat(documentBack.getClaim()).isNull();
    }

    @Test
    void claimNotificationTest() {
        Claim claim = getClaimRandomSampleGenerator();
        ClaimNotification claimNotificationBack = getClaimNotificationRandomSampleGenerator();

        claim.addClaimNotification(claimNotificationBack);
        assertThat(claim.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getClaim()).isEqualTo(claim);

        claim.removeClaimNotification(claimNotificationBack);
        assertThat(claim.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getClaim()).isNull();

        claim.claimNotifications(new HashSet<>(Set.of(claimNotificationBack)));
        assertThat(claim.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getClaim()).isEqualTo(claim);

        claim.setClaimNotifications(new HashSet<>());
        assertThat(claim.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getClaim()).isNull();
    }

    @Test
    void customerTest() {
        Claim claim = getClaimRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        claim.setCustomer(customerBack);
        assertThat(claim.getCustomer()).isEqualTo(customerBack);

        claim.customer(null);
        assertThat(claim.getCustomer()).isNull();
    }

    @Test
    void agentTest() {
        Claim claim = getClaimRandomSampleGenerator();
        Agent agentBack = getAgentRandomSampleGenerator();

        claim.setAgent(agentBack);
        assertThat(claim.getAgent()).isEqualTo(agentBack);

        claim.agent(null);
        assertThat(claim.getAgent()).isNull();
    }

    @Test
    void administratorTest() {
        Claim claim = getClaimRandomSampleGenerator();
        Administrator administratorBack = getAdministratorRandomSampleGenerator();

        claim.setAdministrator(administratorBack);
        assertThat(claim.getAdministrator()).isEqualTo(administratorBack);

        claim.administrator(null);
        assertThat(claim.getAdministrator()).isNull();
    }

    @Test
    void modelAITest() {
        Claim claim = getClaimRandomSampleGenerator();
        ModelAI modelAIBack = getModelAIRandomSampleGenerator();

        claim.setModelAI(modelAIBack);
        assertThat(claim.getModelAI()).isEqualTo(modelAIBack);

        claim.modelAI(null);
        assertThat(claim.getModelAI()).isNull();
    }

    @Test
    void workflowInstanceTest() {
        Claim claim = getClaimRandomSampleGenerator();
        WorkflowInstance workflowInstanceBack = getWorkflowInstanceRandomSampleGenerator();

        claim.addWorkflowInstance(workflowInstanceBack);
        assertThat(claim.getWorkflowInstances()).containsOnly(workflowInstanceBack);
        assertThat(workflowInstanceBack.getClaim()).isEqualTo(claim);

        claim.removeWorkflowInstance(workflowInstanceBack);
        assertThat(claim.getWorkflowInstances()).doesNotContain(workflowInstanceBack);
        assertThat(workflowInstanceBack.getClaim()).isNull();

        claim.workflowInstances(new HashSet<>(Set.of(workflowInstanceBack)));
        assertThat(claim.getWorkflowInstances()).containsOnly(workflowInstanceBack);
        assertThat(workflowInstanceBack.getClaim()).isEqualTo(claim);

        claim.setWorkflowInstances(new HashSet<>());
        assertThat(claim.getWorkflowInstances()).doesNotContain(workflowInstanceBack);
        assertThat(workflowInstanceBack.getClaim()).isNull();
    }
}
