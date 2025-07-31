package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ClaimNotificationCriteriaTest {

    @Test
    void newClaimNotificationCriteriaHasAllFiltersNullTest() {
        var claimNotificationCriteria = new ClaimNotificationCriteria();
        assertThat(claimNotificationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void claimNotificationCriteriaFluentMethodsCreatesFiltersTest() {
        var claimNotificationCriteria = new ClaimNotificationCriteria();

        setAllFilters(claimNotificationCriteria);

        assertThat(claimNotificationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void claimNotificationCriteriaCopyCreatesNullFilterTest() {
        var claimNotificationCriteria = new ClaimNotificationCriteria();
        var copy = claimNotificationCriteria.copy();

        assertThat(claimNotificationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(claimNotificationCriteria)
        );
    }

    @Test
    void claimNotificationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var claimNotificationCriteria = new ClaimNotificationCriteria();
        setAllFilters(claimNotificationCriteria);

        var copy = claimNotificationCriteria.copy();

        assertThat(claimNotificationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(claimNotificationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var claimNotificationCriteria = new ClaimNotificationCriteria();

        assertThat(claimNotificationCriteria).hasToString("ClaimNotificationCriteria{}");
    }

    private static void setAllFilters(ClaimNotificationCriteria claimNotificationCriteria) {
        claimNotificationCriteria.id();
        claimNotificationCriteria.message();
        claimNotificationCriteria.sentDate();
        claimNotificationCriteria.type();
        claimNotificationCriteria.notificationChannelTemplateId();
        claimNotificationCriteria.claimId();
        claimNotificationCriteria.customerId();
        claimNotificationCriteria.agentId();
        claimNotificationCriteria.administratorId();
        claimNotificationCriteria.distinct();
    }

    private static Condition<ClaimNotificationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getMessage()) &&
                condition.apply(criteria.getSentDate()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getClaimId()) &&
                condition.apply(criteria.getCustomerId()) &&
                condition.apply(criteria.getAgentId()) &&
                condition.apply(criteria.getAdministratorId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ClaimNotificationCriteria> copyFiltersAre(
        ClaimNotificationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getMessage(), copy.getMessage()) &&
                condition.apply(criteria.getSentDate(), copy.getSentDate()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getNotificationChannelTemplateId(), copy.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getClaimId(), copy.getClaimId()) &&
                condition.apply(criteria.getCustomerId(), copy.getCustomerId()) &&
                condition.apply(criteria.getAgentId(), copy.getAgentId()) &&
                condition.apply(criteria.getAdministratorId(), copy.getAdministratorId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
