package com.satoripop.service.dto;

import com.satoripop.domain.enumeration.ClaimPriority;
import com.satoripop.domain.enumeration.ClaimStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.Claim} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimDTO implements Serializable {

    private Long id;

    @NotNull
    private String title;

    @NotNull
    private String description;

    @NotNull
    private ClaimPriority priority;

    @NotNull
    private ClaimStatus status;

    private String type;

    @NotNull
    private Instant submissionDate;

    private Instant resolutionDate;

    private Boolean fraudConfirmed;

    private ClaimTemplateDTO claimTemplate;

    private CustomerDTO customer;

    private AgentDTO agent;

    private AdministratorDTO administrator;

    private ModelAIDTO modelAI;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ClaimPriority getPriority() {
        return priority;
    }

    public void setPriority(ClaimPriority priority) {
        this.priority = priority;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Instant getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(Instant submissionDate) {
        this.submissionDate = submissionDate;
    }

    public Instant getResolutionDate() {
        return resolutionDate;
    }

    public void setResolutionDate(Instant resolutionDate) {
        this.resolutionDate = resolutionDate;
    }

    public Boolean getFraudConfirmed() {
        return fraudConfirmed;
    }

    public void setFraudConfirmed(Boolean fraudConfirmed) {
        this.fraudConfirmed = fraudConfirmed;
    }

    public ClaimTemplateDTO getClaimTemplate() {
        return claimTemplate;
    }

    public void setClaimTemplate(ClaimTemplateDTO claimTemplate) {
        this.claimTemplate = claimTemplate;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public AgentDTO getAgent() {
        return agent;
    }

    public void setAgent(AgentDTO agent) {
        this.agent = agent;
    }

    public AdministratorDTO getAdministrator() {
        return administrator;
    }

    public void setAdministrator(AdministratorDTO administrator) {
        this.administrator = administrator;
    }

    public ModelAIDTO getModelAI() {
        return modelAI;
    }

    public void setModelAI(ModelAIDTO modelAI) {
        this.modelAI = modelAI;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimDTO)) {
            return false;
        }

        ClaimDTO claimDTO = (ClaimDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, claimDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimDTO{" +
            "id=" + getId() +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", priority='" + getPriority() + "'" +
            ", status='" + getStatus() + "'" +
            ", type='" + getType() + "'" +
            ", submissionDate='" + getSubmissionDate() + "'" +
            ", resolutionDate='" + getResolutionDate() + "'" +
            ", fraudConfirmed='" + getFraudConfirmed() + "'" +
            ", claimTemplate=" + getClaimTemplate() +
            ", customer=" + getCustomer() +
            ", agent=" + getAgent() +
            ", administrator=" + getAdministrator() +
            ", modelAI=" + getModelAI() +
            "}";
    }
}
