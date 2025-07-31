package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.NotificationChannel} entity. This class is used
 * in {@link com.satoripop.web.rest.NotificationChannelResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /notification-channels?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannelCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter notificationType;

    private StringFilter configuration;

    private LongFilter templateNotificationId;

    private LongFilter notificationChannelTemplateId;

    private Boolean distinct;

    public NotificationChannelCriteria() {}

    public NotificationChannelCriteria(NotificationChannelCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.notificationType = other.optionalNotificationType().map(StringFilter::copy).orElse(null);
        this.configuration = other.optionalConfiguration().map(StringFilter::copy).orElse(null);
        this.templateNotificationId = other.optionalTemplateNotificationId().map(LongFilter::copy).orElse(null);
        this.notificationChannelTemplateId = other.optionalNotificationChannelTemplateId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public NotificationChannelCriteria copy() {
        return new NotificationChannelCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNotificationType() {
        return notificationType;
    }

    public Optional<StringFilter> optionalNotificationType() {
        return Optional.ofNullable(notificationType);
    }

    public StringFilter notificationType() {
        if (notificationType == null) {
            setNotificationType(new StringFilter());
        }
        return notificationType;
    }

    public void setNotificationType(StringFilter notificationType) {
        this.notificationType = notificationType;
    }

    public StringFilter getConfiguration() {
        return configuration;
    }

    public Optional<StringFilter> optionalConfiguration() {
        return Optional.ofNullable(configuration);
    }

    public StringFilter configuration() {
        if (configuration == null) {
            setConfiguration(new StringFilter());
        }
        return configuration;
    }

    public void setConfiguration(StringFilter configuration) {
        this.configuration = configuration;
    }

    public LongFilter getTemplateNotificationId() {
        return templateNotificationId;
    }

    public Optional<LongFilter> optionalTemplateNotificationId() {
        return Optional.ofNullable(templateNotificationId);
    }

    public LongFilter templateNotificationId() {
        if (templateNotificationId == null) {
            setTemplateNotificationId(new LongFilter());
        }
        return templateNotificationId;
    }

    public void setTemplateNotificationId(LongFilter templateNotificationId) {
        this.templateNotificationId = templateNotificationId;
    }

    public LongFilter getNotificationChannelTemplateId() {
        return notificationChannelTemplateId;
    }

    public Optional<LongFilter> optionalNotificationChannelTemplateId() {
        return Optional.ofNullable(notificationChannelTemplateId);
    }

    public LongFilter notificationChannelTemplateId() {
        if (notificationChannelTemplateId == null) {
            setNotificationChannelTemplateId(new LongFilter());
        }
        return notificationChannelTemplateId;
    }

    public void setNotificationChannelTemplateId(LongFilter notificationChannelTemplateId) {
        this.notificationChannelTemplateId = notificationChannelTemplateId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final NotificationChannelCriteria that = (NotificationChannelCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(notificationType, that.notificationType) &&
            Objects.equals(configuration, that.configuration) &&
            Objects.equals(templateNotificationId, that.templateNotificationId) &&
            Objects.equals(notificationChannelTemplateId, that.notificationChannelTemplateId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, notificationType, configuration, templateNotificationId, notificationChannelTemplateId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannelCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNotificationType().map(f -> "notificationType=" + f + ", ").orElse("") +
            optionalConfiguration().map(f -> "configuration=" + f + ", ").orElse("") +
            optionalTemplateNotificationId().map(f -> "templateNotificationId=" + f + ", ").orElse("") +
            optionalNotificationChannelTemplateId().map(f -> "notificationChannelTemplateId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
