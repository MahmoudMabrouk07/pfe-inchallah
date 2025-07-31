package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A FraudDetection.
 */
@Entity
@Table(name = "fraud_detection")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FraudDetection implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "model")
    private Long model;

    @NotNull
    @Column(name = "score", nullable = false)
    private Double score;

    @NotNull
    @Column(name = "detection_date", nullable = false)
    private Instant detectionDate;

    @NotNull
    @Column(name = "risk_level", nullable = false)
    private String riskLevel;

    @NotNull
    @Column(name = "details", nullable = false)
    private String details;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "fraudDetections", "claims" }, allowSetters = true)
    private ModelAI modelAI;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FraudDetection id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getModel() {
        return this.model;
    }

    public FraudDetection model(Long model) {
        this.setModel(model);
        return this;
    }

    public void setModel(Long model) {
        this.model = model;
    }

    public Double getScore() {
        return this.score;
    }

    public FraudDetection score(Double score) {
        this.setScore(score);
        return this;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Instant getDetectionDate() {
        return this.detectionDate;
    }

    public FraudDetection detectionDate(Instant detectionDate) {
        this.setDetectionDate(detectionDate);
        return this;
    }

    public void setDetectionDate(Instant detectionDate) {
        this.detectionDate = detectionDate;
    }

    public String getRiskLevel() {
        return this.riskLevel;
    }

    public FraudDetection riskLevel(String riskLevel) {
        this.setRiskLevel(riskLevel);
        return this;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getDetails() {
        return this.details;
    }

    public FraudDetection details(String details) {
        this.setDetails(details);
        return this;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public ModelAI getModelAI() {
        return this.modelAI;
    }

    public void setModelAI(ModelAI modelAI) {
        this.modelAI = modelAI;
    }

    public FraudDetection modelAI(ModelAI modelAI) {
        this.setModelAI(modelAI);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FraudDetection)) {
            return false;
        }
        return getId() != null && getId().equals(((FraudDetection) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FraudDetection{" +
            "id=" + getId() +
            ", model=" + getModel() +
            ", score=" + getScore() +
            ", detectionDate='" + getDetectionDate() + "'" +
            ", riskLevel='" + getRiskLevel() + "'" +
            ", details='" + getDetails() + "'" +
            "}";
    }
}
