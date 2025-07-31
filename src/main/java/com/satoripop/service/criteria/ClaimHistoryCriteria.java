package com.satoripop.service.criteria;

import com.satoripop.domain.enumeration.ClaimStatus;
import com.satoripop.domain.enumeration.ClaimStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.satoripop.domain.ClaimHistory} entity. This class is used
 * in {@link com.satoripop.web.rest.ClaimHistoryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /claim-histories?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimHistoryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ClaimStatus
     */
    public static class ClaimStatusFilter extends Filter<ClaimStatus> {

        public ClaimStatusFilter() {}

        public ClaimStatusFilter(ClaimStatusFilter filter) {
            super(filter);
        }

        @Override
        public ClaimStatusFilter copy() {
            return new ClaimStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter modificationDate;

    private ClaimStatusFilter oldStatus;

    private ClaimStatusFilter newStatus;

    private StringFilter comment;

    private Boolean distinct;

    public ClaimHistoryCriteria() {}

    public ClaimHistoryCriteria(ClaimHistoryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.modificationDate = other.optionalModificationDate().map(InstantFilter::copy).orElse(null);
        this.oldStatus = other.optionalOldStatus().map(ClaimStatusFilter::copy).orElse(null);
        this.newStatus = other.optionalNewStatus().map(ClaimStatusFilter::copy).orElse(null);
        this.comment = other.optionalComment().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ClaimHistoryCriteria copy() {
        return new ClaimHistoryCriteria(this);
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

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public Optional<InstantFilter> optionalModificationDate() {
        return Optional.ofNullable(modificationDate);
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            setModificationDate(new InstantFilter());
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public ClaimStatusFilter getOldStatus() {
        return oldStatus;
    }

    public Optional<ClaimStatusFilter> optionalOldStatus() {
        return Optional.ofNullable(oldStatus);
    }

    public ClaimStatusFilter oldStatus() {
        if (oldStatus == null) {
            setOldStatus(new ClaimStatusFilter());
        }
        return oldStatus;
    }

    public void setOldStatus(ClaimStatusFilter oldStatus) {
        this.oldStatus = oldStatus;
    }

    public ClaimStatusFilter getNewStatus() {
        return newStatus;
    }

    public Optional<ClaimStatusFilter> optionalNewStatus() {
        return Optional.ofNullable(newStatus);
    }

    public ClaimStatusFilter newStatus() {
        if (newStatus == null) {
            setNewStatus(new ClaimStatusFilter());
        }
        return newStatus;
    }

    public void setNewStatus(ClaimStatusFilter newStatus) {
        this.newStatus = newStatus;
    }

    public StringFilter getComment() {
        return comment;
    }

    public Optional<StringFilter> optionalComment() {
        return Optional.ofNullable(comment);
    }

    public StringFilter comment() {
        if (comment == null) {
            setComment(new StringFilter());
        }
        return comment;
    }

    public void setComment(StringFilter comment) {
        this.comment = comment;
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
        final ClaimHistoryCriteria that = (ClaimHistoryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(oldStatus, that.oldStatus) &&
            Objects.equals(newStatus, that.newStatus) &&
            Objects.equals(comment, that.comment) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, modificationDate, oldStatus, newStatus, comment, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimHistoryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalModificationDate().map(f -> "modificationDate=" + f + ", ").orElse("") +
            optionalOldStatus().map(f -> "oldStatus=" + f + ", ").orElse("") +
            optionalNewStatus().map(f -> "newStatus=" + f + ", ").orElse("") +
            optionalComment().map(f -> "comment=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
