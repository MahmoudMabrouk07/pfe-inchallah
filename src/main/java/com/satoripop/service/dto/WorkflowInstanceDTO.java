package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.WorkflowInstance} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkflowInstanceDTO implements Serializable {

    private Long id;

    @NotNull
    private String currentStep;

    @NotNull
    private Instant startDate;

    private Instant endDate;

    private String description;

    private ClaimDTO claim;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }

    public Instant getStartDate() {
        return startDate;
    }

    public void setStartDate(Instant startDate) {
        this.startDate = startDate;
    }

    public Instant getEndDate() {
        return endDate;
    }

    public void setEndDate(Instant endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ClaimDTO getClaim() {
        return claim;
    }

    public void setClaim(ClaimDTO claim) {
        this.claim = claim;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkflowInstanceDTO)) {
            return false;
        }

        WorkflowInstanceDTO workflowInstanceDTO = (WorkflowInstanceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workflowInstanceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkflowInstanceDTO{" +
            "id=" + getId() +
            ", currentStep='" + getCurrentStep() + "'" +
            ", startDate='" + getStartDate() + "'" +
            ", endDate='" + getEndDate() + "'" +
            ", description='" + getDescription() + "'" +
            ", claim=" + getClaim() +
            "}";
    }
}
