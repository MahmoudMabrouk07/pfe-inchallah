package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkflowInstance.
 */
@Entity
@Table(name = "workflow_instance")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkflowInstance implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "current_step", nullable = false)
    private String currentStep;

    @NotNull
    @Column(name = "start_date", nullable = false)
    private Instant startDate;

    @Column(name = "end_date")
    private Instant endDate;

    @Column(name = "description")
    private String description;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "workflowInstance")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "workflowInstance" }, allowSetters = true)
    private Set<Task> tasks = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "workflowInstance")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "workflowInstance" }, allowSetters = true)
    private Set<Gate> gates = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "claimTemplate", "documents", "claimNotifications", "customer", "agent", "administrator", "modelAI", "workflowInstances",
        },
        allowSetters = true
    )
    private Claim claim;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkflowInstance id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurrentStep() {
        return this.currentStep;
    }

    public WorkflowInstance currentStep(String currentStep) {
        this.setCurrentStep(currentStep);
        return this;
    }

    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }

    public Instant getStartDate() {
        return this.startDate;
    }

    public WorkflowInstance startDate(Instant startDate) {
        this.setStartDate(startDate);
        return this;
    }

    public void setStartDate(Instant startDate) {
        this.startDate = startDate;
    }

    public Instant getEndDate() {
        return this.endDate;
    }

    public WorkflowInstance endDate(Instant endDate) {
        this.setEndDate(endDate);
        return this;
    }

    public void setEndDate(Instant endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return this.description;
    }

    public WorkflowInstance description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Task> getTasks() {
        return this.tasks;
    }

    public void setTasks(Set<Task> tasks) {
        if (this.tasks != null) {
            this.tasks.forEach(i -> i.setWorkflowInstance(null));
        }
        if (tasks != null) {
            tasks.forEach(i -> i.setWorkflowInstance(this));
        }
        this.tasks = tasks;
    }

    public WorkflowInstance tasks(Set<Task> tasks) {
        this.setTasks(tasks);
        return this;
    }

    public WorkflowInstance addTask(Task task) {
        this.tasks.add(task);
        task.setWorkflowInstance(this);
        return this;
    }

    public WorkflowInstance removeTask(Task task) {
        this.tasks.remove(task);
        task.setWorkflowInstance(null);
        return this;
    }

    public Set<Gate> getGates() {
        return this.gates;
    }

    public void setGates(Set<Gate> gates) {
        if (this.gates != null) {
            this.gates.forEach(i -> i.setWorkflowInstance(null));
        }
        if (gates != null) {
            gates.forEach(i -> i.setWorkflowInstance(this));
        }
        this.gates = gates;
    }

    public WorkflowInstance gates(Set<Gate> gates) {
        this.setGates(gates);
        return this;
    }

    public WorkflowInstance addGate(Gate gate) {
        this.gates.add(gate);
        gate.setWorkflowInstance(this);
        return this;
    }

    public WorkflowInstance removeGate(Gate gate) {
        this.gates.remove(gate);
        gate.setWorkflowInstance(null);
        return this;
    }

    public Claim getClaim() {
        return this.claim;
    }

    public void setClaim(Claim claim) {
        this.claim = claim;
    }

    public WorkflowInstance claim(Claim claim) {
        this.setClaim(claim);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkflowInstance)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkflowInstance) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkflowInstance{" +
            "id=" + getId() +
            ", currentStep='" + getCurrentStep() + "'" +
            ", startDate='" + getStartDate() + "'" +
            ", endDate='" + getEndDate() + "'" +
            ", description='" + getDescription() + "'" +
            "}";
    }
}
