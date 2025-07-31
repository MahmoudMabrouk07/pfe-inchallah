package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FraudDetectionCriteriaTest {

    @Test
    void newFraudDetectionCriteriaHasAllFiltersNullTest() {
        var fraudDetectionCriteria = new FraudDetectionCriteria();
        assertThat(fraudDetectionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fraudDetectionCriteriaFluentMethodsCreatesFiltersTest() {
        var fraudDetectionCriteria = new FraudDetectionCriteria();

        setAllFilters(fraudDetectionCriteria);

        assertThat(fraudDetectionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fraudDetectionCriteriaCopyCreatesNullFilterTest() {
        var fraudDetectionCriteria = new FraudDetectionCriteria();
        var copy = fraudDetectionCriteria.copy();

        assertThat(fraudDetectionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fraudDetectionCriteria)
        );
    }

    @Test
    void fraudDetectionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fraudDetectionCriteria = new FraudDetectionCriteria();
        setAllFilters(fraudDetectionCriteria);

        var copy = fraudDetectionCriteria.copy();

        assertThat(fraudDetectionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fraudDetectionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fraudDetectionCriteria = new FraudDetectionCriteria();

        assertThat(fraudDetectionCriteria).hasToString("FraudDetectionCriteria{}");
    }

    private static void setAllFilters(FraudDetectionCriteria fraudDetectionCriteria) {
        fraudDetectionCriteria.id();
        fraudDetectionCriteria.model();
        fraudDetectionCriteria.score();
        fraudDetectionCriteria.detectionDate();
        fraudDetectionCriteria.riskLevel();
        fraudDetectionCriteria.details();
        fraudDetectionCriteria.modelAIId();
        fraudDetectionCriteria.distinct();
    }

    private static Condition<FraudDetectionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getModel()) &&
                condition.apply(criteria.getScore()) &&
                condition.apply(criteria.getDetectionDate()) &&
                condition.apply(criteria.getRiskLevel()) &&
                condition.apply(criteria.getDetails()) &&
                condition.apply(criteria.getModelAIId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FraudDetectionCriteria> copyFiltersAre(
        FraudDetectionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getModel(), copy.getModel()) &&
                condition.apply(criteria.getScore(), copy.getScore()) &&
                condition.apply(criteria.getDetectionDate(), copy.getDetectionDate()) &&
                condition.apply(criteria.getRiskLevel(), copy.getRiskLevel()) &&
                condition.apply(criteria.getDetails(), copy.getDetails()) &&
                condition.apply(criteria.getModelAIId(), copy.getModelAIId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
