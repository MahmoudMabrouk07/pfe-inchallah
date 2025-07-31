package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.ModelAI} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModelAIDTO implements Serializable {

    private Long id;

    @NotNull
    private Double fraudScore;

    @NotNull
    private String classification;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getFraudScore() {
        return fraudScore;
    }

    public void setFraudScore(Double fraudScore) {
        this.fraudScore = fraudScore;
    }

    public String getClassification() {
        return classification;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ModelAIDTO)) {
            return false;
        }

        ModelAIDTO modelAIDTO = (ModelAIDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, modelAIDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModelAIDTO{" +
            "id=" + getId() +
            ", fraudScore=" + getFraudScore() +
            ", classification='" + getClassification() + "'" +
            "}";
    }
}
