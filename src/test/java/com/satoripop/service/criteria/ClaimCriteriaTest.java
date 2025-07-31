package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ClaimCriteriaTest {

    @Test
    void newClaimCriteriaHasAllFiltersNullTest() {
        var claimCriteria = new ClaimCriteria();
        assertThat(claimCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void claimCriteriaFluentMethodsCreatesFiltersTest() {
        var claimCriteria = new ClaimCriteria();

        setAllFilters(claimCriteria);

        assertThat(claimCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void claimCriteriaCopyCreatesNullFilterTest() {
        var claimCriteria = new ClaimCriteria();
        var copy = claimCriteria.copy();

        assertThat(claimCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(claimCriteria)
        );
    }

    @Test
    void claimCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var claimCriteria = new ClaimCriteria();
        setAllFilters(claimCriteria);

        var copy = claimCriteria.copy();

        assertThat(claimCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(claimCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var claimCriteria = new ClaimCriteria();

        assertThat(claimCriteria).hasToString("ClaimCriteria{}");
    }

    private static void setAllFilters(ClaimCriteria claimCriteria) {
        claimCriteria.id();
        claimCriteria.title();
        claimCriteria.description();
        claimCriteria.priority();
        claimCriteria.status();
        claimCriteria.type();
        claimCriteria.submissionDate();
        claimCriteria.resolutionDate();
        claimCriteria.fraudConfirmed();
        claimCriteria.claimTemplateId();
        claimCriteria.documentId();
        claimCriteria.claimNotificationId();
        claimCriteria.customerId();
        claimCriteria.agentId();
        claimCriteria.administratorId();
        claimCriteria.modelAIId();
        claimCriteria.workflowInstanceId();
        claimCriteria.distinct();
    }

    private static Condition<ClaimCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getPriority()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getSubmissionDate()) &&
                condition.apply(criteria.getResolutionDate()) &&
                condition.apply(criteria.getFraudConfirmed()) &&
                condition.apply(criteria.getClaimTemplateId()) &&
                condition.apply(criteria.getDocumentId()) &&
                condition.apply(criteria.getClaimNotificationId()) &&
                condition.apply(criteria.getCustomerId()) &&
                condition.apply(criteria.getAgentId()) &&
                condition.apply(criteria.getAdministratorId()) &&
                condition.apply(criteria.getModelAIId()) &&
                condition.apply(criteria.getWorkflowInstanceId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ClaimCriteria> copyFiltersAre(ClaimCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getPriority(), copy.getPriority()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getSubmissionDate(), copy.getSubmissionDate()) &&
                condition.apply(criteria.getResolutionDate(), copy.getResolutionDate()) &&
                condition.apply(criteria.getFraudConfirmed(), copy.getFraudConfirmed()) &&
                condition.apply(criteria.getClaimTemplateId(), copy.getClaimTemplateId()) &&
                condition.apply(criteria.getDocumentId(), copy.getDocumentId()) &&
                condition.apply(criteria.getClaimNotificationId(), copy.getClaimNotificationId()) &&
                condition.apply(criteria.getCustomerId(), copy.getCustomerId()) &&
                condition.apply(criteria.getAgentId(), copy.getAgentId()) &&
                condition.apply(criteria.getAdministratorId(), copy.getAdministratorId()) &&
                condition.apply(criteria.getModelAIId(), copy.getModelAIId()) &&
                condition.apply(criteria.getWorkflowInstanceId(), copy.getWorkflowInstanceId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
