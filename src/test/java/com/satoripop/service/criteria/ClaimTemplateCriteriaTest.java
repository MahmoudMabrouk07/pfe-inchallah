package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ClaimTemplateCriteriaTest {

    @Test
    void newClaimTemplateCriteriaHasAllFiltersNullTest() {
        var claimTemplateCriteria = new ClaimTemplateCriteria();
        assertThat(claimTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void claimTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var claimTemplateCriteria = new ClaimTemplateCriteria();

        setAllFilters(claimTemplateCriteria);

        assertThat(claimTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void claimTemplateCriteriaCopyCreatesNullFilterTest() {
        var claimTemplateCriteria = new ClaimTemplateCriteria();
        var copy = claimTemplateCriteria.copy();

        assertThat(claimTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(claimTemplateCriteria)
        );
    }

    @Test
    void claimTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var claimTemplateCriteria = new ClaimTemplateCriteria();
        setAllFilters(claimTemplateCriteria);

        var copy = claimTemplateCriteria.copy();

        assertThat(claimTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(claimTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var claimTemplateCriteria = new ClaimTemplateCriteria();

        assertThat(claimTemplateCriteria).hasToString("ClaimTemplateCriteria{}");
    }

    private static void setAllFilters(ClaimTemplateCriteria claimTemplateCriteria) {
        claimTemplateCriteria.id();
        claimTemplateCriteria.name();
        claimTemplateCriteria.type();
        claimTemplateCriteria.fieldTemplateId();
        claimTemplateCriteria.claimId();
        claimTemplateCriteria.distinct();
    }

    private static Condition<ClaimTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getFieldTemplateId()) &&
                condition.apply(criteria.getClaimId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ClaimTemplateCriteria> copyFiltersAre(
        ClaimTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getFieldTemplateId(), copy.getFieldTemplateId()) &&
                condition.apply(criteria.getClaimId(), copy.getClaimId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
