package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.ClaimNotification} entity. This class is used
 * in {@link com.satoripop.web.rest.ClaimNotificationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /claim-notifications?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimNotificationCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter message;

    private InstantFilter sentDate;

    private StringFilter type;

    private LongFilter notificationChannelTemplateId;

    private LongFilter claimId;

    private LongFilter customerId;

    private LongFilter agentId;

    private LongFilter administratorId;

    private Boolean distinct;

    public ClaimNotificationCriteria() {}

    public ClaimNotificationCriteria(ClaimNotificationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.message = other.optionalMessage().map(StringFilter::copy).orElse(null);
        this.sentDate = other.optionalSentDate().map(InstantFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.notificationChannelTemplateId = other.optionalNotificationChannelTemplateId().map(LongFilter::copy).orElse(null);
        this.claimId = other.optionalClaimId().map(LongFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.agentId = other.optionalAgentId().map(LongFilter::copy).orElse(null);
        this.administratorId = other.optionalAdministratorId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ClaimNotificationCriteria copy() {
        return new ClaimNotificationCriteria(this);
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

    public StringFilter getMessage() {
        return message;
    }

    public Optional<StringFilter> optionalMessage() {
        return Optional.ofNullable(message);
    }

    public StringFilter message() {
        if (message == null) {
            setMessage(new StringFilter());
        }
        return message;
    }

    public void setMessage(StringFilter message) {
        this.message = message;
    }

    public InstantFilter getSentDate() {
        return sentDate;
    }

    public Optional<InstantFilter> optionalSentDate() {
        return Optional.ofNullable(sentDate);
    }

    public InstantFilter sentDate() {
        if (sentDate == null) {
            setSentDate(new InstantFilter());
        }
        return sentDate;
    }

    public void setSentDate(InstantFilter sentDate) {
        this.sentDate = sentDate;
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

    public LongFilter getClaimId() {
        return claimId;
    }

    public Optional<LongFilter> optionalClaimId() {
        return Optional.ofNullable(claimId);
    }

    public LongFilter claimId() {
        if (claimId == null) {
            setClaimId(new LongFilter());
        }
        return claimId;
    }

    public void setClaimId(LongFilter claimId) {
        this.claimId = claimId;
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
    }

    public LongFilter getAgentId() {
        return agentId;
    }

    public Optional<LongFilter> optionalAgentId() {
        return Optional.ofNullable(agentId);
    }

    public LongFilter agentId() {
        if (agentId == null) {
            setAgentId(new LongFilter());
        }
        return agentId;
    }

    public void setAgentId(LongFilter agentId) {
        this.agentId = agentId;
    }

    public LongFilter getAdministratorId() {
        return administratorId;
    }

    public Optional<LongFilter> optionalAdministratorId() {
        return Optional.ofNullable(administratorId);
    }

    public LongFilter administratorId() {
        if (administratorId == null) {
            setAdministratorId(new LongFilter());
        }
        return administratorId;
    }

    public void setAdministratorId(LongFilter administratorId) {
        this.administratorId = administratorId;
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
        final ClaimNotificationCriteria that = (ClaimNotificationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(message, that.message) &&
            Objects.equals(sentDate, that.sentDate) &&
            Objects.equals(type, that.type) &&
            Objects.equals(notificationChannelTemplateId, that.notificationChannelTemplateId) &&
            Objects.equals(claimId, that.claimId) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(agentId, that.agentId) &&
            Objects.equals(administratorId, that.administratorId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            message,
            sentDate,
            type,
            notificationChannelTemplateId,
            claimId,
            customerId,
            agentId,
            administratorId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimNotificationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMessage().map(f -> "message=" + f + ", ").orElse("") +
            optionalSentDate().map(f -> "sentDate=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalNotificationChannelTemplateId().map(f -> "notificationChannelTemplateId=" + f + ", ").orElse("") +
            optionalClaimId().map(f -> "claimId=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalAgentId().map(f -> "agentId=" + f + ", ").orElse("") +
            optionalAdministratorId().map(f -> "administratorId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
