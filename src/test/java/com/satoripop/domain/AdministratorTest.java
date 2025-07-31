package com.satoripop.domain;

import static com.satoripop.domain.AdministratorTestSamples.*;
import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AdministratorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Administrator.class);
        Administrator administrator1 = getAdministratorSample1();
        Administrator administrator2 = new Administrator();
        assertThat(administrator1).isNotEqualTo(administrator2);

        administrator2.setId(administrator1.getId());
        assertThat(administrator1).isEqualTo(administrator2);

        administrator2 = getAdministratorSample2();
        assertThat(administrator1).isNotEqualTo(administrator2);
    }

    @Test
    void claimNotificationTest() {
        Administrator administrator = getAdministratorRandomSampleGenerator();
        ClaimNotification claimNotificationBack = getClaimNotificationRandomSampleGenerator();

        administrator.addClaimNotification(claimNotificationBack);
        assertThat(administrator.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getAdministrator()).isEqualTo(administrator);

        administrator.removeClaimNotification(claimNotificationBack);
        assertThat(administrator.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getAdministrator()).isNull();

        administrator.claimNotifications(new HashSet<>(Set.of(claimNotificationBack)));
        assertThat(administrator.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getAdministrator()).isEqualTo(administrator);

        administrator.setClaimNotifications(new HashSet<>());
        assertThat(administrator.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getAdministrator()).isNull();
    }

    @Test
    void organizationTest() {
        Administrator administrator = getAdministratorRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        administrator.setOrganization(organizationBack);
        assertThat(administrator.getOrganization()).isEqualTo(organizationBack);

        administrator.organization(null);
        assertThat(administrator.getOrganization()).isNull();
    }

    @Test
    void claimTest() {
        Administrator administrator = getAdministratorRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        administrator.addClaim(claimBack);
        assertThat(administrator.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getAdministrator()).isEqualTo(administrator);

        administrator.removeClaim(claimBack);
        assertThat(administrator.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getAdministrator()).isNull();

        administrator.claims(new HashSet<>(Set.of(claimBack)));
        assertThat(administrator.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getAdministrator()).isEqualTo(administrator);

        administrator.setClaims(new HashSet<>());
        assertThat(administrator.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getAdministrator()).isNull();
    }
}
