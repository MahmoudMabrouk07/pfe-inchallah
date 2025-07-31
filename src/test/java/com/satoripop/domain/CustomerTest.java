package com.satoripop.domain;

import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.CustomerTestSamples.*;
import static com.satoripop.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CustomerTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Customer.class);
        Customer customer1 = getCustomerSample1();
        Customer customer2 = new Customer();
        assertThat(customer1).isNotEqualTo(customer2);

        customer2.setId(customer1.getId());
        assertThat(customer1).isEqualTo(customer2);

        customer2 = getCustomerSample2();
        assertThat(customer1).isNotEqualTo(customer2);
    }

    @Test
    void claimNotificationTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        ClaimNotification claimNotificationBack = getClaimNotificationRandomSampleGenerator();

        customer.addClaimNotification(claimNotificationBack);
        assertThat(customer.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getCustomer()).isEqualTo(customer);

        customer.removeClaimNotification(claimNotificationBack);
        assertThat(customer.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getCustomer()).isNull();

        customer.claimNotifications(new HashSet<>(Set.of(claimNotificationBack)));
        assertThat(customer.getClaimNotifications()).containsOnly(claimNotificationBack);
        assertThat(claimNotificationBack.getCustomer()).isEqualTo(customer);

        customer.setClaimNotifications(new HashSet<>());
        assertThat(customer.getClaimNotifications()).doesNotContain(claimNotificationBack);
        assertThat(claimNotificationBack.getCustomer()).isNull();
    }

    @Test
    void organizationTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        customer.setOrganization(organizationBack);
        assertThat(customer.getOrganization()).isEqualTo(organizationBack);

        customer.organization(null);
        assertThat(customer.getOrganization()).isNull();
    }

    @Test
    void claimTest() {
        Customer customer = getCustomerRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        customer.addClaim(claimBack);
        assertThat(customer.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getCustomer()).isEqualTo(customer);

        customer.removeClaim(claimBack);
        assertThat(customer.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getCustomer()).isNull();

        customer.claims(new HashSet<>(Set.of(claimBack)));
        assertThat(customer.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getCustomer()).isEqualTo(customer);

        customer.setClaims(new HashSet<>());
        assertThat(customer.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getCustomer()).isNull();
    }
}
