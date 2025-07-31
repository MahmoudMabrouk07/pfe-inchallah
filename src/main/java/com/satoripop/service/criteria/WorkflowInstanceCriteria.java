package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.WorkflowInstance} entity. This class is used
 * in {@link com.satoripop.web.rest.WorkflowInstanceResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /workflow-instances?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkflowInstanceCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter currentStep;

    private InstantFilter startDate;

    private InstantFilter endDate;

    private StringFilter description;

    private LongFilter taskId;

    private LongFilter gateId;

    private LongFilter claimId;

    private Boolean distinct;

    public WorkflowInstanceCriteria() {}

    public WorkflowInstanceCriteria(WorkflowInstanceCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.currentStep = other.optionalCurrentStep().map(StringFilter::copy).orElse(null);
        this.startDate = other.optionalStartDate().map(InstantFilter::copy).orElse(null);
        this.endDate = other.optionalEndDate().map(InstantFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.taskId = other.optionalTaskId().map(LongFilter::copy).orElse(null);
        this.gateId = other.optionalGateId().map(LongFilter::copy).orElse(null);
        this.claimId = other.optionalClaimId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkflowInstanceCriteria copy() {
        return new WorkflowInstanceCriteria(this);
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

    public StringFilter getCurrentStep() {
        return currentStep;
    }

    public Optional<StringFilter> optionalCurrentStep() {
        return Optional.ofNullable(currentStep);
    }

    public StringFilter currentStep() {
        if (currentStep == null) {
            setCurrentStep(new StringFilter());
        }
        return currentStep;
    }

    public void setCurrentStep(StringFilter currentStep) {
        this.currentStep = currentStep;
    }

    public InstantFilter getStartDate() {
        return startDate;
    }

    public Optional<InstantFilter> optionalStartDate() {
        return Optional.ofNullable(startDate);
    }

    public InstantFilter startDate() {
        if (startDate == null) {
            setStartDate(new InstantFilter());
        }
        return startDate;
    }

    public void setStartDate(InstantFilter startDate) {
        this.startDate = startDate;
    }

    public InstantFilter getEndDate() {
        return endDate;
    }

    public Optional<InstantFilter> optionalEndDate() {
        return Optional.ofNullable(endDate);
    }

    public InstantFilter endDate() {
        if (endDate == null) {
            setEndDate(new InstantFilter());
        }
        return endDate;
    }

    public void setEndDate(InstantFilter endDate) {
        this.endDate = endDate;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public LongFilter getTaskId() {
        return taskId;
    }

    public Optional<LongFilter> optionalTaskId() {
        return Optional.ofNullable(taskId);
    }

    public LongFilter taskId() {
        if (taskId == null) {
            setTaskId(new LongFilter());
        }
        return taskId;
    }

    public void setTaskId(LongFilter taskId) {
        this.taskId = taskId;
    }

    public LongFilter getGateId() {
        return gateId;
    }

    public Optional<LongFilter> optionalGateId() {
        return Optional.ofNullable(gateId);
    }

    public LongFilter gateId() {
        if (gateId == null) {
            setGateId(new LongFilter());
        }
        return gateId;
    }

    public void setGateId(LongFilter gateId) {
        this.gateId = gateId;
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
        final WorkflowInstanceCriteria that = (WorkflowInstanceCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(currentStep, that.currentStep) &&
            Objects.equals(startDate, that.startDate) &&
            Objects.equals(endDate, that.endDate) &&
            Objects.equals(description, that.description) &&
            Objects.equals(taskId, that.taskId) &&
            Objects.equals(gateId, that.gateId) &&
            Objects.equals(claimId, that.claimId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, currentStep, startDate, endDate, description, taskId, gateId, claimId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkflowInstanceCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCurrentStep().map(f -> "currentStep=" + f + ", ").orElse("") +
            optionalStartDate().map(f -> "startDate=" + f + ", ").orElse("") +
            optionalEndDate().map(f -> "endDate=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalTaskId().map(f -> "taskId=" + f + ", ").orElse("") +
            optionalGateId().map(f -> "gateId=" + f + ", ").orElse("") +
            optionalClaimId().map(f -> "claimId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
