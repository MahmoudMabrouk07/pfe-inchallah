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
 * A ClaimNotification.
 */
@Entity
@Table(name = "claim_notification")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimNotification implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "message", nullable = false)
    private String message;

    @NotNull
    @Column(name = "sent_date", nullable = false)
    private Instant sentDate;

    @NotNull
    @Column(name = "type", nullable = false)
    private String type;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "claimNotification")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "notificationChannel", "templateNotification", "claimNotification" }, allowSetters = true)
    private Set<NotificationChannelTemplate> notificationChannelTemplates = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "claimTemplate", "documents", "claimNotifications", "customer", "agent", "administrator", "modelAI", "workflowInstances",
        },
        allowSetters = true
    )
    private Claim claim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Agent agent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Administrator administrator;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ClaimNotification id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return this.message;
    }

    public ClaimNotification message(String message) {
        this.setMessage(message);
        return this;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Instant getSentDate() {
        return this.sentDate;
    }

    public ClaimNotification sentDate(Instant sentDate) {
        this.setSentDate(sentDate);
        return this;
    }

    public void setSentDate(Instant sentDate) {
        this.sentDate = sentDate;
    }

    public String getType() {
        return this.type;
    }

    public ClaimNotification type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Set<NotificationChannelTemplate> getNotificationChannelTemplates() {
        return this.notificationChannelTemplates;
    }

    public void setNotificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        if (this.notificationChannelTemplates != null) {
            this.notificationChannelTemplates.forEach(i -> i.setClaimNotification(null));
        }
        if (notificationChannelTemplates != null) {
            notificationChannelTemplates.forEach(i -> i.setClaimNotification(this));
        }
        this.notificationChannelTemplates = notificationChannelTemplates;
    }

    public ClaimNotification notificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        this.setNotificationChannelTemplates(notificationChannelTemplates);
        return this;
    }

    public ClaimNotification addNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.add(notificationChannelTemplate);
        notificationChannelTemplate.setClaimNotification(this);
        return this;
    }

    public ClaimNotification removeNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.remove(notificationChannelTemplate);
        notificationChannelTemplate.setClaimNotification(null);
        return this;
    }

    public Claim getClaim() {
        return this.claim;
    }

    public void setClaim(Claim claim) {
        this.claim = claim;
    }

    public ClaimNotification claim(Claim claim) {
        this.setClaim(claim);
        return this;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public ClaimNotification customer(Customer customer) {
        this.setCustomer(customer);
        return this;
    }

    public Agent getAgent() {
        return this.agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public ClaimNotification agent(Agent agent) {
        this.setAgent(agent);
        return this;
    }

    public Administrator getAdministrator() {
        return this.administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public ClaimNotification administrator(Administrator administrator) {
        this.setAdministrator(administrator);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimNotification)) {
            return false;
        }
        return getId() != null && getId().equals(((ClaimNotification) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimNotification{" +
            "id=" + getId() +
            ", message='" + getMessage() + "'" +
            ", sentDate='" + getSentDate() + "'" +
            ", type='" + getType() + "'" +
            "}";
    }
}
