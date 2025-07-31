package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.FieldTemplate} entity. This class is used
 * in {@link com.satoripop.web.rest.FieldTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /field-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FieldTemplateCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter fieldName;

    private StringFilter fieldType;

    private StringFilter regexValidation;

    private LongFilter claimTemplateId;

    private Boolean distinct;

    public FieldTemplateCriteria() {}

    public FieldTemplateCriteria(FieldTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.fieldName = other.optionalFieldName().map(StringFilter::copy).orElse(null);
        this.fieldType = other.optionalFieldType().map(StringFilter::copy).orElse(null);
        this.regexValidation = other.optionalRegexValidation().map(StringFilter::copy).orElse(null);
        this.claimTemplateId = other.optionalClaimTemplateId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FieldTemplateCriteria copy() {
        return new FieldTemplateCriteria(this);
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

    public StringFilter getFieldName() {
        return fieldName;
    }

    public Optional<StringFilter> optionalFieldName() {
        return Optional.ofNullable(fieldName);
    }

    public StringFilter fieldName() {
        if (fieldName == null) {
            setFieldName(new StringFilter());
        }
        return fieldName;
    }

    public void setFieldName(StringFilter fieldName) {
        this.fieldName = fieldName;
    }

    public StringFilter getFieldType() {
        return fieldType;
    }

    public Optional<StringFilter> optionalFieldType() {
        return Optional.ofNullable(fieldType);
    }

    public StringFilter fieldType() {
        if (fieldType == null) {
            setFieldType(new StringFilter());
        }
        return fieldType;
    }

    public void setFieldType(StringFilter fieldType) {
        this.fieldType = fieldType;
    }

    public StringFilter getRegexValidation() {
        return regexValidation;
    }

    public Optional<StringFilter> optionalRegexValidation() {
        return Optional.ofNullable(regexValidation);
    }

    public StringFilter regexValidation() {
        if (regexValidation == null) {
            setRegexValidation(new StringFilter());
        }
        return regexValidation;
    }

    public void setRegexValidation(StringFilter regexValidation) {
        this.regexValidation = regexValidation;
    }

    public LongFilter getClaimTemplateId() {
        return claimTemplateId;
    }

    public Optional<LongFilter> optionalClaimTemplateId() {
        return Optional.ofNullable(claimTemplateId);
    }

    public LongFilter claimTemplateId() {
        if (claimTemplateId == null) {
            setClaimTemplateId(new LongFilter());
        }
        return claimTemplateId;
    }

    public void setClaimTemplateId(LongFilter claimTemplateId) {
        this.claimTemplateId = claimTemplateId;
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
        final FieldTemplateCriteria that = (FieldTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(fieldName, that.fieldName) &&
            Objects.equals(fieldType, that.fieldType) &&
            Objects.equals(regexValidation, that.regexValidation) &&
            Objects.equals(claimTemplateId, that.claimTemplateId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fieldName, fieldType, regexValidation, claimTemplateId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FieldTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFieldName().map(f -> "fieldName=" + f + ", ").orElse("") +
            optionalFieldType().map(f -> "fieldType=" + f + ", ").orElse("") +
            optionalRegexValidation().map(f -> "regexValidation=" + f + ", ").orElse("") +
            optionalClaimTemplateId().map(f -> "claimTemplateId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
