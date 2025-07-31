package com.satoripop.domain;

import static com.satoripop.domain.AdministratorTestSamples.*;
import static com.satoripop.domain.AgentTestSamples.*;
import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.CustomerTestSamples.*;
import static com.satoripop.domain.NotificationChannelTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClaimNotificationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimNotification.class);
        ClaimNotification claimNotification1 = getClaimNotificationSample1();
        ClaimNotification claimNotification2 = new ClaimNotification();
        assertThat(claimNotification1).isNotEqualTo(claimNotification2);

        claimNotification2.setId(claimNotification1.getId());
        assertThat(claimNotification1).isEqualTo(claimNotification2);

        claimNotification2 = getClaimNotificationSample2();
        assertThat(claimNotification1).isNotEqualTo(claimNotification2);
    }

    @Test
    void notificationChannelTemplateTest() {
        ClaimNotification claimNotification = getClaimNotificationRandomSampleGenerator();
        NotificationChannelTemplate notificationChannelTemplateBack = getNotificationChannelTemplateRandomSampleGenerator();

        claimNotification.addNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(claimNotification.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getClaimNotification()).isEqualTo(claimNotification);

        claimNotification.removeNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(claimNotification.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getClaimNotification()).isNull();

        claimNotification.notificationChannelTemplates(new HashSet<>(Set.of(notificationChannelTemplateBack)));
        assertThat(claimNotification.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getClaimNotification()).isEqualTo(claimNotification);

        claimNotification.setNotificationChannelTemplates(new HashSet<>());
        assertThat(claimNotification.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getClaimNotification()).isNull();
    }

    @Test
    void claimTest() {
        ClaimNotification claimNotification = getClaimNotificationRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        claimNotification.setClaim(claimBack);
        assertThat(claimNotification.getClaim()).isEqualTo(claimBack);

        claimNotification.claim(null);
        assertThat(claimNotification.getClaim()).isNull();
    }

    @Test
    void customerTest() {
        ClaimNotification claimNotification = getClaimNotificationRandomSampleGenerator();
        Customer customerBack = getCustomerRandomSampleGenerator();

        claimNotification.setCustomer(customerBack);
        assertThat(claimNotification.getCustomer()).isEqualTo(customerBack);

        claimNotification.customer(null);
        assertThat(claimNotification.getCustomer()).isNull();
    }

    @Test
    void agentTest() {
        ClaimNotification claimNotification = getClaimNotificationRandomSampleGenerator();
        Agent agentBack = getAgentRandomSampleGenerator();

        claimNotification.setAgent(agentBack);
        assertThat(claimNotification.getAgent()).isEqualTo(agentBack);

        claimNotification.agent(null);
        assertThat(claimNotification.getAgent()).isNull();
    }

    @Test
    void administratorTest() {
        ClaimNotification claimNotification = getClaimNotificationRandomSampleGenerator();
        Administrator administratorBack = getAdministratorRandomSampleGenerator();

        claimNotification.setAdministrator(administratorBack);
        assertThat(claimNotification.getAdministrator()).isEqualTo(administratorBack);

        claimNotification.administrator(null);
        assertThat(claimNotification.getAdministrator()).isNull();
    }
}
