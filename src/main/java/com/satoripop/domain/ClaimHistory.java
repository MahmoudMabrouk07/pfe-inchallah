package com.satoripop.domain;

import com.satoripop.domain.enumeration.ClaimStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ClaimHistory.
 */
@Entity
@Table(name = "claim_history")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "modification_date", nullable = false)
    private Instant modificationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "old_status")
    private ClaimStatus oldStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", nullable = false)
    private ClaimStatus newStatus;

    @Column(name = "comment")
    private String comment;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ClaimHistory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getModificationDate() {
        return this.modificationDate;
    }

    public ClaimHistory modificationDate(Instant modificationDate) {
        this.setModificationDate(modificationDate);
        return this;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public ClaimStatus getOldStatus() {
        return this.oldStatus;
    }

    public ClaimHistory oldStatus(ClaimStatus oldStatus) {
        this.setOldStatus(oldStatus);
        return this;
    }

    public void setOldStatus(ClaimStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    public ClaimStatus getNewStatus() {
        return this.newStatus;
    }

    public ClaimHistory newStatus(ClaimStatus newStatus) {
        this.setNewStatus(newStatus);
        return this;
    }

    public void setNewStatus(ClaimStatus newStatus) {
        this.newStatus = newStatus;
    }

    public String getComment() {
        return this.comment;
    }

    public ClaimHistory comment(String comment) {
        this.setComment(comment);
        return this;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimHistory)) {
            return false;
        }
        return getId() != null && getId().equals(((ClaimHistory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimHistory{" +
            "id=" + getId() +
            ", modificationDate='" + getModificationDate() + "'" +
            ", oldStatus='" + getOldStatus() + "'" +
            ", newStatus='" + getNewStatus() + "'" +
            ", comment='" + getComment() + "'" +
            "}";
    }
}
