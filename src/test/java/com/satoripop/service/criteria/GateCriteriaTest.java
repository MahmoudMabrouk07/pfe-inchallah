package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class GateCriteriaTest {

    @Test
    void newGateCriteriaHasAllFiltersNullTest() {
        var gateCriteria = new GateCriteria();
        assertThat(gateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void gateCriteriaFluentMethodsCreatesFiltersTest() {
        var gateCriteria = new GateCriteria();

        setAllFilters(gateCriteria);

        assertThat(gateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void gateCriteriaCopyCreatesNullFilterTest() {
        var gateCriteria = new GateCriteria();
        var copy = gateCriteria.copy();

        assertThat(gateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(gateCriteria)
        );
    }

    @Test
    void gateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var gateCriteria = new GateCriteria();
        setAllFilters(gateCriteria);

        var copy = gateCriteria.copy();

        assertThat(gateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(gateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var gateCriteria = new GateCriteria();

        assertThat(gateCriteria).hasToString("GateCriteria{}");
    }

    private static void setAllFilters(GateCriteria gateCriteria) {
        gateCriteria.id();
        gateCriteria.condition();
        gateCriteria.actionSiVrai();
        gateCriteria.actionSiFaux();
        gateCriteria.workflowInstanceId();
        gateCriteria.distinct();
    }

    private static Condition<GateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCondition()) &&
                condition.apply(criteria.getActionSiVrai()) &&
                condition.apply(criteria.getActionSiFaux()) &&
                condition.apply(criteria.getWorkflowInstanceId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<GateCriteria> copyFiltersAre(GateCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCondition(), copy.getCondition()) &&
                condition.apply(criteria.getActionSiVrai(), copy.getActionSiVrai()) &&
                condition.apply(criteria.getActionSiFaux(), copy.getActionSiFaux()) &&
                condition.apply(criteria.getWorkflowInstanceId(), copy.getWorkflowInstanceId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
