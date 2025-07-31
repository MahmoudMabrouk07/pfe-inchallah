package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.Gate} entity. This class is used
 * in {@link com.satoripop.web.rest.GateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /gates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GateCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter condition;

    private StringFilter actionSiVrai;

    private StringFilter actionSiFaux;

    private LongFilter workflowInstanceId;

    private Boolean distinct;

    public GateCriteria() {}

    public GateCriteria(GateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.condition = other.optionalCondition().map(StringFilter::copy).orElse(null);
        this.actionSiVrai = other.optionalActionSiVrai().map(StringFilter::copy).orElse(null);
        this.actionSiFaux = other.optionalActionSiFaux().map(StringFilter::copy).orElse(null);
        this.workflowInstanceId = other.optionalWorkflowInstanceId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public GateCriteria copy() {
        return new GateCriteria(this);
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

    public StringFilter getCondition() {
        return condition;
    }

    public Optional<StringFilter> optionalCondition() {
        return Optional.ofNullable(condition);
    }

    public StringFilter condition() {
        if (condition == null) {
            setCondition(new StringFilter());
        }
        return condition;
    }

    public void setCondition(StringFilter condition) {
        this.condition = condition;
    }

    public StringFilter getActionSiVrai() {
        return actionSiVrai;
    }

    public Optional<StringFilter> optionalActionSiVrai() {
        return Optional.ofNullable(actionSiVrai);
    }

    public StringFilter actionSiVrai() {
        if (actionSiVrai == null) {
            setActionSiVrai(new StringFilter());
        }
        return actionSiVrai;
    }

    public void setActionSiVrai(StringFilter actionSiVrai) {
        this.actionSiVrai = actionSiVrai;
    }

    public StringFilter getActionSiFaux() {
        return actionSiFaux;
    }

    public Optional<StringFilter> optionalActionSiFaux() {
        return Optional.ofNullable(actionSiFaux);
    }

    public StringFilter actionSiFaux() {
        if (actionSiFaux == null) {
            setActionSiFaux(new StringFilter());
        }
        return actionSiFaux;
    }

    public void setActionSiFaux(StringFilter actionSiFaux) {
        this.actionSiFaux = actionSiFaux;
    }

    public LongFilter getWorkflowInstanceId() {
        return workflowInstanceId;
    }

    public Optional<LongFilter> optionalWorkflowInstanceId() {
        return Optional.ofNullable(workflowInstanceId);
    }

    public LongFilter workflowInstanceId() {
        if (workflowInstanceId == null) {
            setWorkflowInstanceId(new LongFilter());
        }
        return workflowInstanceId;
    }

    public void setWorkflowInstanceId(LongFilter workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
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
        final GateCriteria that = (GateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(condition, that.condition) &&
            Objects.equals(actionSiVrai, that.actionSiVrai) &&
            Objects.equals(actionSiFaux, that.actionSiFaux) &&
            Objects.equals(workflowInstanceId, that.workflowInstanceId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, condition, actionSiVrai, actionSiFaux, workflowInstanceId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCondition().map(f -> "condition=" + f + ", ").orElse("") +
            optionalActionSiVrai().map(f -> "actionSiVrai=" + f + ", ").orElse("") +
            optionalActionSiFaux().map(f -> "actionSiFaux=" + f + ", ").orElse("") +
            optionalWorkflowInstanceId().map(f -> "workflowInstanceId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
