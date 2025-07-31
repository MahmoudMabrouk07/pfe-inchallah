package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.Gate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GateDTO implements Serializable {

    private Long id;

    @NotNull
    private String condition;

    @NotNull
    private String actionSiVrai;

    @NotNull
    private String actionSiFaux;

    private WorkflowInstanceDTO workflowInstance;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getActionSiVrai() {
        return actionSiVrai;
    }

    public void setActionSiVrai(String actionSiVrai) {
        this.actionSiVrai = actionSiVrai;
    }

    public String getActionSiFaux() {
        return actionSiFaux;
    }

    public void setActionSiFaux(String actionSiFaux) {
        this.actionSiFaux = actionSiFaux;
    }

    public WorkflowInstanceDTO getWorkflowInstance() {
        return workflowInstance;
    }

    public void setWorkflowInstance(WorkflowInstanceDTO workflowInstance) {
        this.workflowInstance = workflowInstance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GateDTO)) {
            return false;
        }

        GateDTO gateDTO = (GateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, gateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GateDTO{" +
            "id=" + getId() +
            ", condition='" + getCondition() + "'" +
            ", actionSiVrai='" + getActionSiVrai() + "'" +
            ", actionSiFaux='" + getActionSiFaux() + "'" +
            ", workflowInstance=" + getWorkflowInstance() +
            "}";
    }
}
