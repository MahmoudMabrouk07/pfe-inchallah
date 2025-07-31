package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.ClaimTemplate} entity. This class is used
 * in {@link com.satoripop.web.rest.ClaimTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /claim-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimTemplateCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter name;

    private StringFilter type;

    private LongFilter fieldTemplateId;

    private LongFilter claimId;

    private Boolean distinct;

    public ClaimTemplateCriteria() {}

    public ClaimTemplateCriteria(ClaimTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.fieldTemplateId = other.optionalFieldTemplateId().map(LongFilter::copy).orElse(null);
        this.claimId = other.optionalClaimId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ClaimTemplateCriteria copy() {
        return new ClaimTemplateCriteria(this);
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

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getType() {
        return type;
    }

    public Optional<StringFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public StringFilter type() {
        if (type == null) {
            setType(new StringFilter());
        }
        return type;
    }

    public void setType(StringFilter type) {
        this.type = type;
    }

    public LongFilter getFieldTemplateId() {
        return fieldTemplateId;
    }

    public Optional<LongFilter> optionalFieldTemplateId() {
        return Optional.ofNullable(fieldTemplateId);
    }

    public LongFilter fieldTemplateId() {
        if (fieldTemplateId == null) {
            setFieldTemplateId(new LongFilter());
        }
        return fieldTemplateId;
    }

    public void setFieldTemplateId(LongFilter fieldTemplateId) {
        this.fieldTemplateId = fieldTemplateId;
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
        final ClaimTemplateCriteria that = (ClaimTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(name, that.name) &&
            Objects.equals(type, that.type) &&
            Objects.equals(fieldTemplateId, that.fieldTemplateId) &&
            Objects.equals(claimId, that.claimId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, fieldTemplateId, claimId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalFieldTemplateId().map(f -> "fieldTemplateId=" + f + ", ").orElse("") +
            optionalClaimId().map(f -> "claimId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
