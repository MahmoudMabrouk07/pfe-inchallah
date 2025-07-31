package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TemplateNotificationCriteriaTest {

    @Test
    void newTemplateNotificationCriteriaHasAllFiltersNullTest() {
        var templateNotificationCriteria = new TemplateNotificationCriteria();
        assertThat(templateNotificationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void templateNotificationCriteriaFluentMethodsCreatesFiltersTest() {
        var templateNotificationCriteria = new TemplateNotificationCriteria();

        setAllFilters(templateNotificationCriteria);

        assertThat(templateNotificationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void templateNotificationCriteriaCopyCreatesNullFilterTest() {
        var templateNotificationCriteria = new TemplateNotificationCriteria();
        var copy = templateNotificationCriteria.copy();

        assertThat(templateNotificationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(templateNotificationCriteria)
        );
    }

    @Test
    void templateNotificationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var templateNotificationCriteria = new TemplateNotificationCriteria();
        setAllFilters(templateNotificationCriteria);

        var copy = templateNotificationCriteria.copy();

        assertThat(templateNotificationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(templateNotificationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var templateNotificationCriteria = new TemplateNotificationCriteria();

        assertThat(templateNotificationCriteria).hasToString("TemplateNotificationCriteria{}");
    }

    private static void setAllFilters(TemplateNotificationCriteria templateNotificationCriteria) {
        templateNotificationCriteria.id();
        templateNotificationCriteria.name();
        templateNotificationCriteria.type();
        templateNotificationCriteria.notificationChannelId();
        templateNotificationCriteria.notificationChannelTemplateId();
        templateNotificationCriteria.distinct();
    }

    private static Condition<TemplateNotificationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getNotificationChannelId()) &&
                condition.apply(criteria.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TemplateNotificationCriteria> copyFiltersAre(
        TemplateNotificationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getNotificationChannelId(), copy.getNotificationChannelId()) &&
                condition.apply(criteria.getNotificationChannelTemplateId(), copy.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
