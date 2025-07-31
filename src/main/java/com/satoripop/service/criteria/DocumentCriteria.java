package com.satoripop.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.Document} entity. This class is used
 * in {@link com.satoripop.web.rest.DocumentResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /documents?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter fileName;

    private StringFilter type;

    private StringFilter link;

    private InstantFilter dateUpload;

    private StringFilter uploadedBy;

    private LongFilter claimId;

    private Boolean distinct;

    public DocumentCriteria() {}

    public DocumentCriteria(DocumentCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.fileName = other.optionalFileName().map(StringFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.link = other.optionalLink().map(StringFilter::copy).orElse(null);
        this.dateUpload = other.optionalDateUpload().map(InstantFilter::copy).orElse(null);
        this.uploadedBy = other.optionalUploadedBy().map(StringFilter::copy).orElse(null);
        this.claimId = other.optionalClaimId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DocumentCriteria copy() {
        return new DocumentCriteria(this);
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

    public StringFilter getFileName() {
        return fileName;
    }

    public Optional<StringFilter> optionalFileName() {
        return Optional.ofNullable(fileName);
    }

    public StringFilter fileName() {
        if (fileName == null) {
            setFileName(new StringFilter());
        }
        return fileName;
    }

    public void setFileName(StringFilter fileName) {
        this.fileName = fileName;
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

    public StringFilter getLink() {
        return link;
    }

    public Optional<StringFilter> optionalLink() {
        return Optional.ofNullable(link);
    }

    public StringFilter link() {
        if (link == null) {
            setLink(new StringFilter());
        }
        return link;
    }

    public void setLink(StringFilter link) {
        this.link = link;
    }

    public InstantFilter getDateUpload() {
        return dateUpload;
    }

    public Optional<InstantFilter> optionalDateUpload() {
        return Optional.ofNullable(dateUpload);
    }

    public InstantFilter dateUpload() {
        if (dateUpload == null) {
            setDateUpload(new InstantFilter());
        }
        return dateUpload;
    }

    public void setDateUpload(InstantFilter dateUpload) {
        this.dateUpload = dateUpload;
    }

    public StringFilter getUploadedBy() {
        return uploadedBy;
    }

    public Optional<StringFilter> optionalUploadedBy() {
        return Optional.ofNullable(uploadedBy);
    }

    public StringFilter uploadedBy() {
        if (uploadedBy == null) {
            setUploadedBy(new StringFilter());
        }
        return uploadedBy;
    }

    public void setUploadedBy(StringFilter uploadedBy) {
        this.uploadedBy = uploadedBy;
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
        final DocumentCriteria that = (DocumentCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(fileName, that.fileName) &&
            Objects.equals(type, that.type) &&
            Objects.equals(link, that.link) &&
            Objects.equals(dateUpload, that.dateUpload) &&
            Objects.equals(uploadedBy, that.uploadedBy) &&
            Objects.equals(claimId, that.claimId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fileName, type, link, dateUpload, uploadedBy, claimId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFileName().map(f -> "fileName=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalLink().map(f -> "link=" + f + ", ").orElse("") +
            optionalDateUpload().map(f -> "dateUpload=" + f + ", ").orElse("") +
            optionalUploadedBy().map(f -> "uploadedBy=" + f + ", ").orElse("") +
            optionalClaimId().map(f -> "claimId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
