package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ClaimHistoryCriteriaTest {

    @Test
    void newClaimHistoryCriteriaHasAllFiltersNullTest() {
        var claimHistoryCriteria = new ClaimHistoryCriteria();
        assertThat(claimHistoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void claimHistoryCriteriaFluentMethodsCreatesFiltersTest() {
        var claimHistoryCriteria = new ClaimHistoryCriteria();

        setAllFilters(claimHistoryCriteria);

        assertThat(claimHistoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void claimHistoryCriteriaCopyCreatesNullFilterTest() {
        var claimHistoryCriteria = new ClaimHistoryCriteria();
        var copy = claimHistoryCriteria.copy();

        assertThat(claimHistoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(claimHistoryCriteria)
        );
    }

    @Test
    void claimHistoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var claimHistoryCriteria = new ClaimHistoryCriteria();
        setAllFilters(claimHistoryCriteria);

        var copy = claimHistoryCriteria.copy();

        assertThat(claimHistoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(claimHistoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var claimHistoryCriteria = new ClaimHistoryCriteria();

        assertThat(claimHistoryCriteria).hasToString("ClaimHistoryCriteria{}");
    }

    private static void setAllFilters(ClaimHistoryCriteria claimHistoryCriteria) {
        claimHistoryCriteria.id();
        claimHistoryCriteria.modificationDate();
        claimHistoryCriteria.oldStatus();
        claimHistoryCriteria.newStatus();
        claimHistoryCriteria.comment();
        claimHistoryCriteria.distinct();
    }

    private static Condition<ClaimHistoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getModificationDate()) &&
                condition.apply(criteria.getOldStatus()) &&
                condition.apply(criteria.getNewStatus()) &&
                condition.apply(criteria.getComment()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ClaimHistoryCriteria> copyFiltersAre(
        ClaimHistoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getModificationDate(), copy.getModificationDate()) &&
                condition.apply(criteria.getOldStatus(), copy.getOldStatus()) &&
                condition.apply(criteria.getNewStatus(), copy.getNewStatus()) &&
                condition.apply(criteria.getComment(), copy.getComment()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
