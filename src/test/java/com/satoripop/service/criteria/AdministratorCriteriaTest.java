package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AdministratorCriteriaTest {

    @Test
    void newAdministratorCriteriaHasAllFiltersNullTest() {
        var administratorCriteria = new AdministratorCriteria();
        assertThat(administratorCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void administratorCriteriaFluentMethodsCreatesFiltersTest() {
        var administratorCriteria = new AdministratorCriteria();

        setAllFilters(administratorCriteria);

        assertThat(administratorCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void administratorCriteriaCopyCreatesNullFilterTest() {
        var administratorCriteria = new AdministratorCriteria();
        var copy = administratorCriteria.copy();

        assertThat(administratorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(administratorCriteria)
        );
    }

    @Test
    void administratorCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var administratorCriteria = new AdministratorCriteria();
        setAllFilters(administratorCriteria);

        var copy = administratorCriteria.copy();

        assertThat(administratorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(administratorCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var administratorCriteria = new AdministratorCriteria();

        assertThat(administratorCriteria).hasToString("AdministratorCriteria{}");
    }

    private static void setAllFilters(AdministratorCriteria administratorCriteria) {
        administratorCriteria.id();
        administratorCriteria.firstName();
        administratorCriteria.lastName();
        administratorCriteria.email();
        administratorCriteria.password();
        administratorCriteria.phoneNumber();
        administratorCriteria.department();
        administratorCriteria.userId();
        administratorCriteria.claimNotificationId();
        administratorCriteria.organizationId();
        administratorCriteria.claimId();
        administratorCriteria.distinct();
    }

    private static Condition<AdministratorCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFirstName()) &&
                condition.apply(criteria.getLastName()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getPassword()) &&
                condition.apply(criteria.getPhoneNumber()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getUserId()) &&
                condition.apply(criteria.getClaimNotificationId()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getClaimId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AdministratorCriteria> copyFiltersAre(
        AdministratorCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFirstName(), copy.getFirstName()) &&
                condition.apply(criteria.getLastName(), copy.getLastName()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getPassword(), copy.getPassword()) &&
                condition.apply(criteria.getPhoneNumber(), copy.getPhoneNumber()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getUserId(), copy.getUserId()) &&
                condition.apply(criteria.getClaimNotificationId(), copy.getClaimNotificationId()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getClaimId(), copy.getClaimId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
