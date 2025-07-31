package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ModelAICriteriaTest {

    @Test
    void newModelAICriteriaHasAllFiltersNullTest() {
        var modelAICriteria = new ModelAICriteria();
        assertThat(modelAICriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void modelAICriteriaFluentMethodsCreatesFiltersTest() {
        var modelAICriteria = new ModelAICriteria();

        setAllFilters(modelAICriteria);

        assertThat(modelAICriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void modelAICriteriaCopyCreatesNullFilterTest() {
        var modelAICriteria = new ModelAICriteria();
        var copy = modelAICriteria.copy();

        assertThat(modelAICriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(modelAICriteria)
        );
    }

    @Test
    void modelAICriteriaCopyDuplicatesEveryExistingFilterTest() {
        var modelAICriteria = new ModelAICriteria();
        setAllFilters(modelAICriteria);

        var copy = modelAICriteria.copy();

        assertThat(modelAICriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(modelAICriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var modelAICriteria = new ModelAICriteria();

        assertThat(modelAICriteria).hasToString("ModelAICriteria{}");
    }

    private static void setAllFilters(ModelAICriteria modelAICriteria) {
        modelAICriteria.id();
        modelAICriteria.fraudScore();
        modelAICriteria.classification();
        modelAICriteria.fraudDetectionId();
        modelAICriteria.claimId();
        modelAICriteria.distinct();
    }

    private static Condition<ModelAICriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFraudScore()) &&
                condition.apply(criteria.getClassification()) &&
                condition.apply(criteria.getFraudDetectionId()) &&
                condition.apply(criteria.getClaimId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ModelAICriteria> copyFiltersAre(ModelAICriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFraudScore(), copy.getFraudScore()) &&
                condition.apply(criteria.getClassification(), copy.getClassification()) &&
                condition.apply(criteria.getFraudDetectionId(), copy.getFraudDetectionId()) &&
                condition.apply(criteria.getClaimId(), copy.getClaimId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
