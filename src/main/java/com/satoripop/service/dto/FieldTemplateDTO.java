package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.FieldTemplate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FieldTemplateDTO implements Serializable {

    private Long id;

    @NotNull
    private String fieldName;

    @NotNull
    private String fieldType;

    private String regexValidation;

    private ClaimTemplateDTO claimTemplate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public String getRegexValidation() {
        return regexValidation;
    }

    public void setRegexValidation(String regexValidation) {
        this.regexValidation = regexValidation;
    }

    public ClaimTemplateDTO getClaimTemplate() {
        return claimTemplate;
    }

    public void setClaimTemplate(ClaimTemplateDTO claimTemplate) {
        this.claimTemplate = claimTemplate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FieldTemplateDTO)) {
            return false;
        }

        FieldTemplateDTO fieldTemplateDTO = (FieldTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, fieldTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FieldTemplateDTO{" +
            "id=" + getId() +
            ", fieldName='" + getFieldName() + "'" +
            ", fieldType='" + getFieldType() + "'" +
            ", regexValidation='" + getRegexValidation() + "'" +
            ", claimTemplate=" + getClaimTemplate() +
            "}";
    }
}
