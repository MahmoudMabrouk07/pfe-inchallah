package com.satoripop.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class NotificationChannelTemplateCriteriaTest {

    @Test
    void newNotificationChannelTemplateCriteriaHasAllFiltersNullTest() {
        var notificationChannelTemplateCriteria = new NotificationChannelTemplateCriteria();
        assertThat(notificationChannelTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void notificationChannelTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var notificationChannelTemplateCriteria = new NotificationChannelTemplateCriteria();

        setAllFilters(notificationChannelTemplateCriteria);

        assertThat(notificationChannelTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void notificationChannelTemplateCriteriaCopyCreatesNullFilterTest() {
        var notificationChannelTemplateCriteria = new NotificationChannelTemplateCriteria();
        var copy = notificationChannelTemplateCriteria.copy();

        assertThat(notificationChannelTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationChannelTemplateCriteria)
        );
    }

    @Test
    void notificationChannelTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var notificationChannelTemplateCriteria = new NotificationChannelTemplateCriteria();
        setAllFilters(notificationChannelTemplateCriteria);

        var copy = notificationChannelTemplateCriteria.copy();

        assertThat(notificationChannelTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationChannelTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var notificationChannelTemplateCriteria = new NotificationChannelTemplateCriteria();

        assertThat(notificationChannelTemplateCriteria).hasToString("NotificationChannelTemplateCriteria{}");
    }

    private static void setAllFilters(NotificationChannelTemplateCriteria notificationChannelTemplateCriteria) {
        notificationChannelTemplateCriteria.id();
        notificationChannelTemplateCriteria.notificationId();
        notificationChannelTemplateCriteria.channelNotificationId();
        notificationChannelTemplateCriteria.notificationChannelId();
        notificationChannelTemplateCriteria.templateNotificationId();
        notificationChannelTemplateCriteria.claimNotificationId();
        notificationChannelTemplateCriteria.distinct();
    }

    private static Condition<NotificationChannelTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getNotificationId()) &&
                condition.apply(criteria.getChannelNotificationId()) &&
                condition.apply(criteria.getNotificationChannelId()) &&
                condition.apply(criteria.getTemplateNotificationId()) &&
                condition.apply(criteria.getClaimNotificationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<NotificationChannelTemplateCriteria> copyFiltersAre(
        NotificationChannelTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNotificationId(), copy.getNotificationId()) &&
                condition.apply(criteria.getChannelNotificationId(), copy.getChannelNotificationId()) &&
                condition.apply(criteria.getNotificationChannelId(), copy.getNotificationChannelId()) &&
                condition.apply(criteria.getTemplateNotificationId(), copy.getTemplateNotificationId()) &&
                condition.apply(criteria.getClaimNotificationId(), copy.getClaimNotificationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
