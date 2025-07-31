package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ModelAI.
 */
@Entity
@Table(name = "model_ai")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModelAI implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fraud_score", nullable = false)
    private Double fraudScore;

    @NotNull
    @Column(name = "classification", nullable = false)
    private String classification;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "modelAI")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "modelAI" }, allowSetters = true)
    private Set<FraudDetection> fraudDetections = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "modelAI")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "claimTemplate", "documents", "claimNotifications", "customer", "agent", "administrator", "modelAI", "workflowInstances",
        },
        allowSetters = true
    )
    private Set<Claim> claims = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ModelAI id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getFraudScore() {
        return this.fraudScore;
    }

    public ModelAI fraudScore(Double fraudScore) {
        this.setFraudScore(fraudScore);
        return this;
    }

    public void setFraudScore(Double fraudScore) {
        this.fraudScore = fraudScore;
    }

    public String getClassification() {
        return this.classification;
    }

    public ModelAI classification(String classification) {
        this.setClassification(classification);
        return this;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    public Set<FraudDetection> getFraudDetections() {
        return this.fraudDetections;
    }

    public void setFraudDetections(Set<FraudDetection> fraudDetections) {
        if (this.fraudDetections != null) {
            this.fraudDetections.forEach(i -> i.setModelAI(null));
        }
        if (fraudDetections != null) {
            fraudDetections.forEach(i -> i.setModelAI(this));
        }
        this.fraudDetections = fraudDetections;
    }

    public ModelAI fraudDetections(Set<FraudDetection> fraudDetections) {
        this.setFraudDetections(fraudDetections);
        return this;
    }

    public ModelAI addFraudDetection(FraudDetection fraudDetection) {
        this.fraudDetections.add(fraudDetection);
        fraudDetection.setModelAI(this);
        return this;
    }

    public ModelAI removeFraudDetection(FraudDetection fraudDetection) {
        this.fraudDetections.remove(fraudDetection);
        fraudDetection.setModelAI(null);
        return this;
    }

    public Set<Claim> getClaims() {
        return this.claims;
    }

    public void setClaims(Set<Claim> claims) {
        if (this.claims != null) {
            this.claims.forEach(i -> i.setModelAI(null));
        }
        if (claims != null) {
            claims.forEach(i -> i.setModelAI(this));
        }
        this.claims = claims;
    }

    public ModelAI claims(Set<Claim> claims) {
        this.setClaims(claims);
        return this;
    }

    public ModelAI addClaim(Claim claim) {
        this.claims.add(claim);
        claim.setModelAI(this);
        return this;
    }

    public ModelAI removeClaim(Claim claim) {
        this.claims.remove(claim);
        claim.setModelAI(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ModelAI)) {
            return false;
        }
        return getId() != null && getId().equals(((ModelAI) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModelAI{" +
            "id=" + getId() +
            ", fraudScore=" + getFraudScore() +
            ", classification='" + getClassification() + "'" +
            "}";
    }
}
