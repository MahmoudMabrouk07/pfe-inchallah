package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.ModelAI} entity. This class is used
 * in {@link com.satoripop.web.rest.ModelAIResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /model-ais?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModelAICriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DoubleFilter fraudScore;

    private StringFilter classification;

    private LongFilter fraudDetectionId;

    private LongFilter claimId;

    private Boolean distinct;

    public ModelAICriteria() {}

    public ModelAICriteria(ModelAICriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.fraudScore = other.optionalFraudScore().map(DoubleFilter::copy).orElse(null);
        this.classification = other.optionalClassification().map(StringFilter::copy).orElse(null);
        this.fraudDetectionId = other.optionalFraudDetectionId().map(LongFilter::copy).orElse(null);
        this.claimId = other.optionalClaimId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ModelAICriteria copy() {
        return new ModelAICriteria(this);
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

    public DoubleFilter getFraudScore() {
        return fraudScore;
    }

    public Optional<DoubleFilter> optionalFraudScore() {
        return Optional.ofNullable(fraudScore);
    }

    public DoubleFilter fraudScore() {
        if (fraudScore == null) {
            setFraudScore(new DoubleFilter());
        }
        return fraudScore;
    }

    public void setFraudScore(DoubleFilter fraudScore) {
        this.fraudScore = fraudScore;
    }

    public StringFilter getClassification() {
        return classification;
    }

    public Optional<StringFilter> optionalClassification() {
        return Optional.ofNullable(classification);
    }

    public StringFilter classification() {
        if (classification == null) {
            setClassification(new StringFilter());
        }
        return classification;
    }

    public void setClassification(StringFilter classification) {
        this.classification = classification;
    }

    public LongFilter getFraudDetectionId() {
        return fraudDetectionId;
    }

    public Optional<LongFilter> optionalFraudDetectionId() {
        return Optional.ofNullable(fraudDetectionId);
    }

    public LongFilter fraudDetectionId() {
        if (fraudDetectionId == null) {
            setFraudDetectionId(new LongFilter());
        }
        return fraudDetectionId;
    }

    public void setFraudDetectionId(LongFilter fraudDetectionId) {
        this.fraudDetectionId = fraudDetectionId;
    }

    public LongFilter getClaimId() {
        return claimId;
    }

    public Optional<LongFilter> optionalClaimId() {
        return Optional.ofNullable(claimId);
    }

    public LongFilter claimId() {
        if (claimId == null) {
            setClaimId(new LongFilter());
        }
        return claimId;
    }

    public void setClaimId(LongFilter claimId) {
        this.claimId = claimId;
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
        final ModelAICriteria that = (ModelAICriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(fraudScore, that.fraudScore) &&
            Objects.equals(classification, that.classification) &&
            Objects.equals(fraudDetectionId, that.fraudDetectionId) &&
            Objects.equals(claimId, that.claimId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fraudScore, classification, fraudDetectionId, claimId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModelAICriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFraudScore().map(f -> "fraudScore=" + f + ", ").orElse("") +
            optionalClassification().map(f -> "classification=" + f + ", ").orElse("") +
            optionalFraudDetectionId().map(f -> "fraudDetectionId=" + f + ", ").orElse("") +
            optionalClaimId().map(f -> "claimId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
