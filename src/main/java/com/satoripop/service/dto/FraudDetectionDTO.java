package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.FraudDetection} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FraudDetectionDTO implements Serializable {

    private Long id;

    private Long model;

    @NotNull
    private Double score;

    @NotNull
    private Instant detectionDate;

    @NotNull
    private String riskLevel;

    @NotNull
    private String details;

    private ModelAIDTO modelAI;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getModel() {
        return model;
    }

    public void setModel(Long model) {
        this.model = model;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Instant getDetectionDate() {
        return detectionDate;
    }

    public void setDetectionDate(Instant detectionDate) {
        this.detectionDate = detectionDate;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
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
        if (!(o instanceof FraudDetectionDTO)) {
            return false;
        }

        FraudDetectionDTO fraudDetectionDTO = (FraudDetectionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, fraudDetectionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FraudDetectionDTO{" +
            "id=" + getId() +
            ", model=" + getModel() +
            ", score=" + getScore() +
            ", detectionDate='" + getDetectionDate() + "'" +
            ", riskLevel='" + getRiskLevel() + "'" +
            ", details='" + getDetails() + "'" +
            ", modelAI=" + getModelAI() +
            "}";
    }
}
