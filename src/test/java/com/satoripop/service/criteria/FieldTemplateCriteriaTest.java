package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FieldTemplateCriteriaTest {

    @Test
    void newFieldTemplateCriteriaHasAllFiltersNullTest() {
        var fieldTemplateCriteria = new FieldTemplateCriteria();
        assertThat(fieldTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fieldTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var fieldTemplateCriteria = new FieldTemplateCriteria();

        setAllFilters(fieldTemplateCriteria);

        assertThat(fieldTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fieldTemplateCriteriaCopyCreatesNullFilterTest() {
        var fieldTemplateCriteria = new FieldTemplateCriteria();
        var copy = fieldTemplateCriteria.copy();

        assertThat(fieldTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fieldTemplateCriteria)
        );
    }

    @Test
    void fieldTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fieldTemplateCriteria = new FieldTemplateCriteria();
        setAllFilters(fieldTemplateCriteria);

        var copy = fieldTemplateCriteria.copy();

        assertThat(fieldTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fieldTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fieldTemplateCriteria = new FieldTemplateCriteria();

        assertThat(fieldTemplateCriteria).hasToString("FieldTemplateCriteria{}");
    }

    private static void setAllFilters(FieldTemplateCriteria fieldTemplateCriteria) {
        fieldTemplateCriteria.id();
        fieldTemplateCriteria.fieldName();
        fieldTemplateCriteria.fieldType();
        fieldTemplateCriteria.regexValidation();
        fieldTemplateCriteria.claimTemplateId();
        fieldTemplateCriteria.distinct();
    }

    private static Condition<FieldTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFieldName()) &&
                condition.apply(criteria.getFieldType()) &&
                condition.apply(criteria.getRegexValidation()) &&
                condition.apply(criteria.getClaimTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FieldTemplateCriteria> copyFiltersAre(
        FieldTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFieldName(), copy.getFieldName()) &&
                condition.apply(criteria.getFieldType(), copy.getFieldType()) &&
                condition.apply(criteria.getRegexValidation(), copy.getRegexValidation()) &&
                condition.apply(criteria.getClaimTemplateId(), copy.getClaimTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
