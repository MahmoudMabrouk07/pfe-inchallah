package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class NotificationChannelCriteriaTest {

    @Test
    void newNotificationChannelCriteriaHasAllFiltersNullTest() {
        var notificationChannelCriteria = new NotificationChannelCriteria();
        assertThat(notificationChannelCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void notificationChannelCriteriaFluentMethodsCreatesFiltersTest() {
        var notificationChannelCriteria = new NotificationChannelCriteria();

        setAllFilters(notificationChannelCriteria);

        assertThat(notificationChannelCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void notificationChannelCriteriaCopyCreatesNullFilterTest() {
        var notificationChannelCriteria = new NotificationChannelCriteria();
        var copy = notificationChannelCriteria.copy();

        assertThat(notificationChannelCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationChannelCriteria)
        );
    }

    @Test
    void notificationChannelCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var notificationChannelCriteria = new NotificationChannelCriteria();
        setAllFilters(notificationChannelCriteria);

        var copy = notificationChannelCriteria.copy();

        assertThat(notificationChannelCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationChannelCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var notificationChannelCriteria = new NotificationChannelCriteria();

        assertThat(notificationChannelCriteria).hasToString("NotificationChannelCriteria{}");
    }

    private static void setAllFilters(NotificationChannelCriteria notificationChannelCriteria) {
        notificationChannelCriteria.id();
        notificationChannelCriteria.notificationType();
        notificationChannelCriteria.configuration();
        notificationChannelCriteria.templateNotificationId();
        notificationChannelCriteria.notificationChannelTemplateId();
        notificationChannelCriteria.distinct();
    }

    private static Condition<NotificationChannelCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getNotificationType()) &&
                condition.apply(criteria.getConfiguration()) &&
                condition.apply(criteria.getTemplateNotificationId()) &&
                condition.apply(criteria.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<NotificationChannelCriteria> copyFiltersAre(
        NotificationChannelCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNotificationType(), copy.getNotificationType()) &&
                condition.apply(criteria.getConfiguration(), copy.getConfiguration()) &&
                condition.apply(criteria.getTemplateNotificationId(), copy.getTemplateNotificationId()) &&
                condition.apply(criteria.getNotificationChannelTemplateId(), copy.getNotificationChannelTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
