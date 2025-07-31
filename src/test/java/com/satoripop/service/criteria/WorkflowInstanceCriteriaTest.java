package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkflowInstanceCriteriaTest {

    @Test
    void newWorkflowInstanceCriteriaHasAllFiltersNullTest() {
        var workflowInstanceCriteria = new WorkflowInstanceCriteria();
        assertThat(workflowInstanceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workflowInstanceCriteriaFluentMethodsCreatesFiltersTest() {
        var workflowInstanceCriteria = new WorkflowInstanceCriteria();

        setAllFilters(workflowInstanceCriteria);

        assertThat(workflowInstanceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workflowInstanceCriteriaCopyCreatesNullFilterTest() {
        var workflowInstanceCriteria = new WorkflowInstanceCriteria();
        var copy = workflowInstanceCriteria.copy();

        assertThat(workflowInstanceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workflowInstanceCriteria)
        );
    }

    @Test
    void workflowInstanceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workflowInstanceCriteria = new WorkflowInstanceCriteria();
        setAllFilters(workflowInstanceCriteria);

        var copy = workflowInstanceCriteria.copy();

        assertThat(workflowInstanceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workflowInstanceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workflowInstanceCriteria = new WorkflowInstanceCriteria();

        assertThat(workflowInstanceCriteria).hasToString("WorkflowInstanceCriteria{}");
    }

    private static void setAllFilters(WorkflowInstanceCriteria workflowInstanceCriteria) {
        workflowInstanceCriteria.id();
        workflowInstanceCriteria.currentStep();
        workflowInstanceCriteria.startDate();
        workflowInstanceCriteria.endDate();
        workflowInstanceCriteria.description();
        workflowInstanceCriteria.taskId();
        workflowInstanceCriteria.gateId();
        workflowInstanceCriteria.claimId();
        workflowInstanceCriteria.distinct();
    }

    private static Condition<WorkflowInstanceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCurrentStep()) &&
                condition.apply(criteria.getStartDate()) &&
                condition.apply(criteria.getEndDate()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getTaskId()) &&
                condition.apply(criteria.getGateId()) &&
                condition.apply(criteria.getClaimId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkflowInstanceCriteria> copyFiltersAre(
        WorkflowInstanceCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCurrentStep(), copy.getCurrentStep()) &&
                condition.apply(criteria.getStartDate(), copy.getStartDate()) &&
                condition.apply(criteria.getEndDate(), copy.getEndDate()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getTaskId(), copy.getTaskId()) &&
                condition.apply(criteria.getGateId(), copy.getGateId()) &&
                condition.apply(criteria.getClaimId(), copy.getClaimId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
