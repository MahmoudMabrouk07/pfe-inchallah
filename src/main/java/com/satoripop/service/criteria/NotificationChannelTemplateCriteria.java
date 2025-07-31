package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.NotificationChannelTemplate} entity. This class is used
 * in {@link com.satoripop.web.rest.NotificationChannelTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /notification-channel-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannelTemplateCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LongFilter notificationId;

    private LongFilter channelNotificationId;

    private LongFilter notificationChannelId;

    private LongFilter templateNotificationId;

    private LongFilter claimNotificationId;

    private Boolean distinct;

    public NotificationChannelTemplateCriteria() {}

    public NotificationChannelTemplateCriteria(NotificationChannelTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.notificationId = other.optionalNotificationId().map(LongFilter::copy).orElse(null);
        this.channelNotificationId = other.optionalChannelNotificationId().map(LongFilter::copy).orElse(null);
        this.notificationChannelId = other.optionalNotificationChannelId().map(LongFilter::copy).orElse(null);
        this.templateNotificationId = other.optionalTemplateNotificationId().map(LongFilter::copy).orElse(null);
        this.claimNotificationId = other.optionalClaimNotificationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public NotificationChannelTemplateCriteria copy() {
        return new NotificationChannelTemplateCriteria(this);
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

    public LongFilter getNotificationId() {
        return notificationId;
    }

    public Optional<LongFilter> optionalNotificationId() {
        return Optional.ofNullable(notificationId);
    }

    public LongFilter notificationId() {
        if (notificationId == null) {
            setNotificationId(new LongFilter());
        }
        return notificationId;
    }

    public void setNotificationId(LongFilter notificationId) {
        this.notificationId = notificationId;
    }

    public LongFilter getChannelNotificationId() {
        return channelNotificationId;
    }

    public Optional<LongFilter> optionalChannelNotificationId() {
        return Optional.ofNullable(channelNotificationId);
    }

    public LongFilter channelNotificationId() {
        if (channelNotificationId == null) {
            setChannelNotificationId(new LongFilter());
        }
        return channelNotificationId;
    }

    public void setChannelNotificationId(LongFilter channelNotificationId) {
        this.channelNotificationId = channelNotificationId;
    }

    public LongFilter getNotificationChannelId() {
        return notificationChannelId;
    }

    public Optional<LongFilter> optionalNotificationChannelId() {
        return Optional.ofNullable(notificationChannelId);
    }

    public LongFilter notificationChannelId() {
        if (notificationChannelId == null) {
            setNotificationChannelId(new LongFilter());
        }
        return notificationChannelId;
    }

    public void setNotificationChannelId(LongFilter notificationChannelId) {
        this.notificationChannelId = notificationChannelId;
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

    public LongFilter getClaimNotificationId() {
        return claimNotificationId;
    }

    public Optional<LongFilter> optionalClaimNotificationId() {
        return Optional.ofNullable(claimNotificationId);
    }

    public LongFilter claimNotificationId() {
        if (claimNotificationId == null) {
            setClaimNotificationId(new LongFilter());
        }
        return claimNotificationId;
    }

    public void setClaimNotificationId(LongFilter claimNotificationId) {
        this.claimNotificationId = claimNotificationId;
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
        final NotificationChannelTemplateCriteria that = (NotificationChannelTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(notificationId, that.notificationId) &&
            Objects.equals(channelNotificationId, that.channelNotificationId) &&
            Objects.equals(notificationChannelId, that.notificationChannelId) &&
            Objects.equals(templateNotificationId, that.templateNotificationId) &&
            Objects.equals(claimNotificationId, that.claimNotificationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            notificationId,
            channelNotificationId,
            notificationChannelId,
            templateNotificationId,
            claimNotificationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannelTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNotificationId().map(f -> "notificationId=" + f + ", ").orElse("") +
            optionalChannelNotificationId().map(f -> "channelNotificationId=" + f + ", ").orElse("") +
            optionalNotificationChannelId().map(f -> "notificationChannelId=" + f + ", ").orElse("") +
            optionalTemplateNotificationId().map(f -> "templateNotificationId=" + f + ", ").orElse("") +
            optionalClaimNotificationId().map(f -> "claimNotificationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
