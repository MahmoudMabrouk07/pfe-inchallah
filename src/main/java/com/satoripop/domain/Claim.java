package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.satoripop.domain.enumeration.ClaimPriority;
import com.satoripop.domain.enumeration.ClaimStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Claim.
 */
@Entity
@Table(name = "claim")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Claim implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "title", nullable = false)
    private String title;

    @NotNull
    @Column(name = "description", nullable = false)
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private ClaimPriority priority;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ClaimStatus status;

    @Column(name = "type")
    private String type;

    @NotNull
    @Column(name = "submission_date", nullable = false)
    private Instant submissionDate;

    @Column(name = "resolution_date")
    private Instant resolutionDate;

    @Column(name = "fraud_confirmed")
    private Boolean fraudConfirmed;

    @JsonIgnoreProperties(value = { "fieldTemplates", "claim" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private ClaimTemplate claimTemplate;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "claim")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "claim" }, allowSetters = true)
    private Set<Document> documents = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "claim")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "notificationChannelTemplates", "claim", "customer", "agent", "administrator" }, allowSetters = true)
    private Set<ClaimNotification> claimNotifications = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Agent agent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Administrator administrator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Claim claim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "fraudDetections", "claims" }, allowSetters = true)
    private ModelAI modelAI;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "claim")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "tasks", "gates", "claim" }, allowSetters = true)
    private Set<WorkflowInstance> workflowInstances = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Claim id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public Claim title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public Claim description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ClaimPriority getPriority() {
        return this.priority;
    }

    public Claim priority(ClaimPriority priority) {
        this.setPriority(priority);
        return this;
    }

    public void setPriority(ClaimPriority priority) {
        this.priority = priority;
    }

    public ClaimStatus getStatus() {
        return this.status;
    }

    public Claim status(ClaimStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }

    public String getType() {
        return this.type;
    }

    public Claim type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Instant getSubmissionDate() {
        return this.submissionDate;
    }

    public Claim submissionDate(Instant submissionDate) {
        this.setSubmissionDate(submissionDate);
        return this;
    }

    public void setSubmissionDate(Instant submissionDate) {
        this.submissionDate = submissionDate;
    }

    public Instant getResolutionDate() {
        return this.resolutionDate;
    }

    public Claim resolutionDate(Instant resolutionDate) {
        this.setResolutionDate(resolutionDate);
        return this;
    }

    public void setResolutionDate(Instant resolutionDate) {
        this.resolutionDate = resolutionDate;
    }

    public Boolean getFraudConfirmed() {
        return this.fraudConfirmed;
    }

    public Claim fraudConfirmed(Boolean fraudConfirmed) {
        this.setFraudConfirmed(fraudConfirmed);
        return this;
    }

    public void setFraudConfirmed(Boolean fraudConfirmed) {
        this.fraudConfirmed = fraudConfirmed;
    }

    public ClaimTemplate getClaimTemplate() {
        return this.claimTemplate;
    }

    public void setClaimTemplate(ClaimTemplate claimTemplate) {
        this.claimTemplate = claimTemplate;
    }

    public Claim claimTemplate(ClaimTemplate claimTemplate) {
        this.setClaimTemplate(claimTemplate);
        return this;
    }

    public Set<Document> getDocuments() {
        return this.documents;
    }

    public void setDocuments(Set<Document> documents) {
        if (this.documents != null) {
            this.documents.forEach(i -> i.setClaim(null));
        }
        if (documents != null) {
            documents.forEach(i -> i.setClaim(this));
        }
        this.documents = documents;
    }

    public Claim documents(Set<Document> documents) {
        this.setDocuments(documents);
        return this;
    }

    public Claim addDocument(Document document) {
        this.documents.add(document);
        document.setClaim(this);
        return this;
    }

    public Claim removeDocument(Document document) {
        this.documents.remove(document);
        document.setClaim(null);
        return this;
    }

    public Set<ClaimNotification> getClaimNotifications() {
        return this.claimNotifications;
    }

    public void setClaimNotifications(Set<ClaimNotification> claimNotifications) {
        if (this.claimNotifications != null) {
            this.claimNotifications.forEach(i -> i.setClaim(null));
        }
        if (claimNotifications != null) {
            claimNotifications.forEach(i -> i.setClaim(this));
        }
        this.claimNotifications = claimNotifications;
    }

    public Claim claimNotifications(Set<ClaimNotification> claimNotifications) {
        this.setClaimNotifications(claimNotifications);
        return this;
    }

    public Claim addClaimNotification(ClaimNotification claimNotification) {
        this.claimNotifications.add(claimNotification);
        claimNotification.setClaim(this);
        return this;
    }

    public Claim removeClaimNotification(ClaimNotification claimNotification) {
        this.claimNotifications.remove(claimNotification);
        claimNotification.setClaim(null);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Claim customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Agent getAgent() {
        return this.agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public Claim agent(Agent agent) {
        this.setAgent(agent);
        return this;
    }

    public Administrator getAdministrator() {
        return this.administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public Claim administrator(Administrator administrator) {
        this.setAdministrator(administrator);
        return this;
    }

    public ModelAI getModelAI() {
        return this.modelAI;
    }

    public void setModelAI(ModelAI modelAI) {
        this.modelAI = modelAI;
    }

    public Claim modelAI(ModelAI modelAI) {
        this.setModelAI(modelAI);
        return this;
    }

    public Set<WorkflowInstance> getWorkflowInstances() {
        return this.workflowInstances;
    }

    public void setWorkflowInstances(Set<WorkflowInstance> workflowInstances) {
        if (this.workflowInstances != null) {
            this.workflowInstances.forEach(i -> i.setClaim(null));
        }
        if (workflowInstances != null) {
            workflowInstances.forEach(i -> i.setClaim(this));
        }
        this.workflowInstances = workflowInstances;
    }

    public Claim workflowInstances(Set<WorkflowInstance> workflowInstances) {
        this.setWorkflowInstances(workflowInstances);
        return this;
    }

    public Claim addWorkflowInstance(WorkflowInstance workflowInstance) {
        this.workflowInstances.add(workflowInstance);
        workflowInstance.setClaim(this);
        return this;
    }

    public Claim removeWorkflowInstance(WorkflowInstance workflowInstance) {
        this.workflowInstances.remove(workflowInstance);
        workflowInstance.setClaim(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Claim)) {
            return false;
        }
        return getId() != null && getId().equals(((Claim) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Claim{" +
            "id=" + getId() +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", priority='" + getPriority() + "'" +
            ", status='" + getStatus() + "'" +
            ", type='" + getType() + "'" +
            ", submissionDate='" + getSubmissionDate() + "'" +
            ", resolutionDate='" + getResolutionDate() + "'" +
            ", fraudConfirmed='" + getFraudConfirmed() + "'" +
            "}";
    }
}
