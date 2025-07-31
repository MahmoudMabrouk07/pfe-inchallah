package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.TemplateNotification} entity. This class is used
 * in {@link com.satoripop.web.rest.TemplateNotificationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /template-notifications?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TemplateNotificationCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter name;

    private StringFilter type;

    private LongFilter notificationChannelId;

    private LongFilter notificationChannelTemplateId;

    private Boolean distinct;

    public TemplateNotificationCriteria() {}

    public TemplateNotificationCriteria(TemplateNotificationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.notificationChannelId = other.optionalNotificationChannelId().map(LongFilter::copy).orElse(null);
        this.notificationChannelTemplateId = other.optionalNotificationChannelTemplateId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TemplateNotificationCriteria copy() {
        return new TemplateNotificationCriteria(this);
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

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getType() {
        return type;
    }

    public Optional<StringFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public StringFilter type() {
        if (type == null) {
            setType(new StringFilter());
        }
        return type;
    }

    public void setType(StringFilter type) {
        this.type = type;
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
        final TemplateNotificationCriteria that = (TemplateNotificationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(name, that.name) &&
            Objects.equals(type, that.type) &&
            Objects.equals(notificationChannelId, that.notificationChannelId) &&
            Objects.equals(notificationChannelTemplateId, that.notificationChannelTemplateId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, notificationChannelId, notificationChannelTemplateId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TemplateNotificationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalNotificationChannelId().map(f -> "notificationChannelId=" + f + ", ").orElse("") +
            optionalNotificationChannelTemplateId().map(f -> "notificationChannelTemplateId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
