package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Gate.
 */
@Entity
@Table(name = "gate")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Gate implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "jhi_condition", nullable = false)
    private String condition;

    @NotNull
    @Column(name = "action_si_vrai", nullable = false)
    private String actionSiVrai;

    @NotNull
    @Column(name = "action_si_faux", nullable = false)
    private String actionSiFaux;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "tasks", "gates", "claim" }, allowSetters = true)
    private WorkflowInstance workflowInstance;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Gate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCondition() {
        return this.condition;
    }

    public Gate condition(String condition) {
        this.setCondition(condition);
        return this;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getActionSiVrai() {
        return this.actionSiVrai;
    }

    public Gate actionSiVrai(String actionSiVrai) {
        this.setActionSiVrai(actionSiVrai);
        return this;
    }

    public void setActionSiVrai(String actionSiVrai) {
        this.actionSiVrai = actionSiVrai;
    }

    public String getActionSiFaux() {
        return this.actionSiFaux;
    }

    public Gate actionSiFaux(String actionSiFaux) {
        this.setActionSiFaux(actionSiFaux);
        return this;
    }

    public void setActionSiFaux(String actionSiFaux) {
        this.actionSiFaux = actionSiFaux;
    }

    public WorkflowInstance getWorkflowInstance() {
        return this.workflowInstance;
    }

    public void setWorkflowInstance(WorkflowInstance workflowInstance) {
        this.workflowInstance = workflowInstance;
    }

    public Gate workflowInstance(WorkflowInstance workflowInstance) {
        this.setWorkflowInstance(workflowInstance);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Gate)) {
            return false;
        }
        return getId() != null && getId().equals(((Gate) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Gate{" +
            "id=" + getId() +
            ", condition='" + getCondition() + "'" +
            ", actionSiVrai='" + getActionSiVrai() + "'" +
            ", actionSiFaux='" + getActionSiFaux() + "'" +
            "}";
    }
}
