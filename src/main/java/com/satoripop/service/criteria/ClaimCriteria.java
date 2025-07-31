package com.satoripop.service.criteria;

import com.satoripop.domain.enumeration.ClaimPriority;
import com.satoripop.domain.enumeration.ClaimStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.Claim} entity. This class is used
 * in {@link com.satoripop.web.rest.ClaimResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /claims?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ClaimPriority
     */
    public static class ClaimPriorityFilter extends Filter<ClaimPriority> {

        public ClaimPriorityFilter() {}

        public ClaimPriorityFilter(ClaimPriorityFilter filter) {
            super(filter);
        }

        @Override
        public ClaimPriorityFilter copy() {
            return new ClaimPriorityFilter(this);
        }
    }

    /**
     * Class for filtering ClaimStatus
     */
    public static class ClaimStatusFilter extends Filter<ClaimStatus> {

        public ClaimStatusFilter() {}

        public ClaimStatusFilter(ClaimStatusFilter filter) {
            super(filter);
        }

        @Override
        public ClaimStatusFilter copy() {
            return new ClaimStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter title;

    private StringFilter description;

    private ClaimPriorityFilter priority;

    private ClaimStatusFilter status;

    private StringFilter type;

    private InstantFilter submissionDate;

    private InstantFilter resolutionDate;

    private BooleanFilter fraudConfirmed;

    private LongFilter claimTemplateId;

    private LongFilter documentId;

    private LongFilter claimNotificationId;

    private LongFilter customerId;

    private LongFilter agentId;

    private LongFilter administratorId;

    private LongFilter modelAIId;

    private LongFilter workflowInstanceId;

    private Boolean distinct;

    public ClaimCriteria() {}

    public ClaimCriteria(ClaimCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.priority = other.optionalPriority().map(ClaimPriorityFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ClaimStatusFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.submissionDate = other.optionalSubmissionDate().map(InstantFilter::copy).orElse(null);
        this.resolutionDate = other.optionalResolutionDate().map(InstantFilter::copy).orElse(null);
        this.fraudConfirmed = other.optionalFraudConfirmed().map(BooleanFilter::copy).orElse(null);
        this.claimTemplateId = other.optionalClaimTemplateId().map(LongFilter::copy).orElse(null);
        this.documentId = other.optionalDocumentId().map(LongFilter::copy).orElse(null);
        this.claimNotificationId = other.optionalClaimNotificationId().map(LongFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.agentId = other.optionalAgentId().map(LongFilter::copy).orElse(null);
        this.administratorId = other.optionalAdministratorId().map(LongFilter::copy).orElse(null);
        this.modelAIId = other.optionalModelAIId().map(LongFilter::copy).orElse(null);
        this.workflowInstanceId = other.optionalWorkflowInstanceId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ClaimCriteria copy() {
        return new ClaimCriteria(this);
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

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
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

    public ClaimPriorityFilter getPriority() {
        return priority;
    }

    public Optional<ClaimPriorityFilter> optionalPriority() {
        return Optional.ofNullable(priority);
    }

    public ClaimPriorityFilter priority() {
        if (priority == null) {
            setPriority(new ClaimPriorityFilter());
        }
        return priority;
    }

    public void setPriority(ClaimPriorityFilter priority) {
        this.priority = priority;
    }

    public ClaimStatusFilter getStatus() {
        return status;
    }

    public Optional<ClaimStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ClaimStatusFilter status() {
        if (status == null) {
            setStatus(new ClaimStatusFilter());
        }
        return status;
    }

    public void setStatus(ClaimStatusFilter status) {
        this.status = status;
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

    public InstantFilter getSubmissionDate() {
        return submissionDate;
    }

    public Optional<InstantFilter> optionalSubmissionDate() {
        return Optional.ofNullable(submissionDate);
    }

    public InstantFilter submissionDate() {
        if (submissionDate == null) {
            setSubmissionDate(new InstantFilter());
        }
        return submissionDate;
    }

    public void setSubmissionDate(InstantFilter submissionDate) {
        this.submissionDate = submissionDate;
    }

    public InstantFilter getResolutionDate() {
        return resolutionDate;
    }

    public Optional<InstantFilter> optionalResolutionDate() {
        return Optional.ofNullable(resolutionDate);
    }

    public InstantFilter resolutionDate() {
        if (resolutionDate == null) {
            setResolutionDate(new InstantFilter());
        }
        return resolutionDate;
    }

    public void setResolutionDate(InstantFilter resolutionDate) {
        this.resolutionDate = resolutionDate;
    }

    public BooleanFilter getFraudConfirmed() {
        return fraudConfirmed;
    }

    public Optional<BooleanFilter> optionalFraudConfirmed() {
        return Optional.ofNullable(fraudConfirmed);
    }

    public BooleanFilter fraudConfirmed() {
        if (fraudConfirmed == null) {
            setFraudConfirmed(new BooleanFilter());
        }
        return fraudConfirmed;
    }

    public void setFraudConfirmed(BooleanFilter fraudConfirmed) {
        this.fraudConfirmed = fraudConfirmed;
    }

    public LongFilter getClaimTemplateId() {
        return claimTemplateId;
    }

    public Optional<LongFilter> optionalClaimTemplateId() {
        return Optional.ofNullable(claimTemplateId);
    }

    public LongFilter claimTemplateId() {
        if (claimTemplateId == null) {
            setClaimTemplateId(new LongFilter());
        }
        return claimTemplateId;
    }

    public void setClaimTemplateId(LongFilter claimTemplateId) {
        this.claimTemplateId = claimTemplateId;
    }

    public LongFilter getDocumentId() {
        return documentId;
    }

    public Optional<LongFilter> optionalDocumentId() {
        return Optional.ofNullable(documentId);
    }

    public LongFilter documentId() {
        if (documentId == null) {
            setDocumentId(new LongFilter());
        }
        return documentId;
    }

    public void setDocumentId(LongFilter documentId) {
        this.documentId = documentId;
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

    public LongFilter getModelAIId() {
        return modelAIId;
    }

    public Optional<LongFilter> optionalModelAIId() {
        return Optional.ofNullable(modelAIId);
    }

    public LongFilter modelAIId() {
        if (modelAIId == null) {
            setModelAIId(new LongFilter());
        }
        return modelAIId;
    }

    public void setModelAIId(LongFilter modelAIId) {
        this.modelAIId = modelAIId;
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
        final ClaimCriteria that = (ClaimCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(title, that.title) &&
            Objects.equals(description, that.description) &&
            Objects.equals(priority, that.priority) &&
            Objects.equals(status, that.status) &&
            Objects.equals(type, that.type) &&
            Objects.equals(submissionDate, that.submissionDate) &&
            Objects.equals(resolutionDate, that.resolutionDate) &&
            Objects.equals(fraudConfirmed, that.fraudConfirmed) &&
            Objects.equals(claimTemplateId, that.claimTemplateId) &&
            Objects.equals(documentId, that.documentId) &&
            Objects.equals(claimNotificationId, that.claimNotificationId) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(agentId, that.agentId) &&
            Objects.equals(administratorId, that.administratorId) &&
            Objects.equals(modelAIId, that.modelAIId) &&
            Objects.equals(workflowInstanceId, that.workflowInstanceId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            title,
            description,
            priority,
            status,
            type,
            submissionDate,
            resolutionDate,
            fraudConfirmed,
            claimTemplateId,
            documentId,
            claimNotificationId,
            customerId,
            agentId,
            administratorId,
            modelAIId,
            workflowInstanceId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalPriority().map(f -> "priority=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalSubmissionDate().map(f -> "submissionDate=" + f + ", ").orElse("") +
            optionalResolutionDate().map(f -> "resolutionDate=" + f + ", ").orElse("") +
            optionalFraudConfirmed().map(f -> "fraudConfirmed=" + f + ", ").orElse("") +
            optionalClaimTemplateId().map(f -> "claimTemplateId=" + f + ", ").orElse("") +
            optionalDocumentId().map(f -> "documentId=" + f + ", ").orElse("") +
            optionalClaimNotificationId().map(f -> "claimNotificationId=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalAgentId().map(f -> "agentId=" + f + ", ").orElse("") +
            optionalAdministratorId().map(f -> "administratorId=" + f + ", ").orElse("") +
            optionalModelAIId().map(f -> "modelAIId=" + f + ", ").orElse("") +
            optionalWorkflowInstanceId().map(f -> "workflowInstanceId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
