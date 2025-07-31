package com.satoripop.domain;

import static com.satoripop.domain.AgentTestSamples.*;
import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AgentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Agent.class);
        Agent agent1 = getAgentSample1();
        Agent agent2 = new Agent();
        assertThat(agent1).isNotEqualTo(agent2);

        agent2.setId(agent1.getId());
        assertThat(agent1).isEqualTo(agent2);

        agent2 = getAgentSample2();
        assertThat(agent1).isNotEqualTo(agent2);
    }

    @Test
    void claimNotificationTest() {
        Agent agent = getAgentRandomSampleGenerator();
        ClaimNotification claimNotificationBack = getClaimNotificationRandomSampleGenerator();

        agent.addClaimNotification(claimNotificationBack);
        assertThat(agent.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getAgent()).isEqualTo(agent);

        agent.removeClaimNotification(claimNotificationBack);
        assertThat(agent.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getAgent()).isNull();

        agent.claimNotifications(new HashSet<>(Set.of(claimNotificationBack)));
        assertThat(agent.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getAgent()).isEqualTo(agent);

        agent.setClaimNotifications(new HashSet<>());
        assertThat(agent.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getAgent()).isNull();
    }

    @Test
    void organizationTest() {
        Agent agent = getAgentRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        agent.setOrganization(organizationBack);
        assertThat(agent.getOrganization()).isEqualTo(organizationBack);

        agent.organization(null);
        assertThat(agent.getOrganization()).isNull();
    }

    @Test
    void claimTest() {
        Agent agent = getAgentRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        agent.addClaim(claimBack);
        assertThat(agent.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getAgent()).isEqualTo(agent);

        agent.removeClaim(claimBack);
        assertThat(agent.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getAgent()).isNull();

        agent.claims(new HashSet<>(Set.of(claimBack)));
        assertThat(agent.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getAgent()).isEqualTo(agent);

        agent.setClaims(new HashSet<>());
        assertThat(agent.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getAgent()).isNull();
    }
}
