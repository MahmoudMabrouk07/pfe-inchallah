package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.FraudDetection} entity. This class is used
 * in {@link com.satoripop.web.rest.FraudDetectionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /fraud-detections?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FraudDetectionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LongFilter model;

    private DoubleFilter score;

    private InstantFilter detectionDate;

    private StringFilter riskLevel;

    private StringFilter details;

    private LongFilter modelAIId;

    private Boolean distinct;

    public FraudDetectionCriteria() {}

    public FraudDetectionCriteria(FraudDetectionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.model = other.optionalModel().map(LongFilter::copy).orElse(null);
        this.score = other.optionalScore().map(DoubleFilter::copy).orElse(null);
        this.detectionDate = other.optionalDetectionDate().map(InstantFilter::copy).orElse(null);
        this.riskLevel = other.optionalRiskLevel().map(StringFilter::copy).orElse(null);
        this.details = other.optionalDetails().map(StringFilter::copy).orElse(null);
        this.modelAIId = other.optionalModelAIId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FraudDetectionCriteria copy() {
        return new FraudDetectionCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getModel() {
        return model;
    }

    public Optional<LongFilter> optionalModel() {
        return Optional.ofNullable(model);
    }

    public LongFilter model() {
        if (model == null) {
            setModel(new LongFilter());
        }
        return model;
    }

    public void setModel(LongFilter model) {
        this.model = model;
    }

    public DoubleFilter getScore() {
        return score;
    }

    public Optional<DoubleFilter> optionalScore() {
        return Optional.ofNullable(score);
    }

    public DoubleFilter score() {
        if (score == null) {
            setScore(new DoubleFilter());
        }
        return score;
    }

    public void setScore(DoubleFilter score) {
        this.score = score;
    }

    public InstantFilter getDetectionDate() {
        return detectionDate;
    }

    public Optional<InstantFilter> optionalDetectionDate() {
        return Optional.ofNullable(detectionDate);
    }

    public InstantFilter detectionDate() {
        if (detectionDate == null) {
            setDetectionDate(new InstantFilter());
        }
        return detectionDate;
    }

    public void setDetectionDate(InstantFilter detectionDate) {
        this.detectionDate = detectionDate;
    }

    public StringFilter getRiskLevel() {
        return riskLevel;
    }

    public Optional<StringFilter> optionalRiskLevel() {
        return Optional.ofNullable(riskLevel);
    }

    public StringFilter riskLevel() {
        if (riskLevel == null) {
            setRiskLevel(new StringFilter());
        }
        return riskLevel;
    }

    public void setRiskLevel(StringFilter riskLevel) {
        this.riskLevel = riskLevel;
    }

    public StringFilter getDetails() {
        return details;
    }

    public Optional<StringFilter> optionalDetails() {
        return Optional.ofNullable(details);
    }

    public StringFilter details() {
        if (details == null) {
            setDetails(new StringFilter());
        }
        return details;
    }

    public void setDetails(StringFilter details) {
        this.details = details;
    }

    public LongFilter getModelAIId() {
        return modelAIId;
    }

    public Optional<LongFilter> optionalModelAIId() {
        return Optional.ofNullable(modelAIId);
    }

    public LongFilter modelAIId() {
        if (modelAIId == null) {
            setModelAIId(new LongFilter());
        }
        return modelAIId;
    }

    public void setModelAIId(LongFilter modelAIId) {
        this.modelAIId = modelAIId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final FraudDetectionCriteria that = (FraudDetectionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(model, that.model) &&
            Objects.equals(score, that.score) &&
            Objects.equals(detectionDate, that.detectionDate) &&
            Objects.equals(riskLevel, that.riskLevel) &&
            Objects.equals(details, that.details) &&
            Objects.equals(modelAIId, that.modelAIId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, model, score, detectionDate, riskLevel, details, modelAIId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FraudDetectionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalModel().map(f -> "model=" + f + ", ").orElse("") +
            optionalScore().map(f -> "score=" + f + ", ").orElse("") +
            optionalDetectionDate().map(f -> "detectionDate=" + f + ", ").orElse("") +
            optionalRiskLevel().map(f -> "riskLevel=" + f + ", ").orElse("") +
            optionalDetails().map(f -> "details=" + f + ", ").orElse("") +
            optionalModelAIId().map(f -> "modelAIId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
