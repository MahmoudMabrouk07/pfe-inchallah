package com.satoripop.service.dto;

import com.satoripop.domain.enumeration.ClaimStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.ClaimHistory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimHistoryDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant modificationDate;

    private ClaimStatus oldStatus;

    @NotNull
    private ClaimStatus newStatus;

    private String comment;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(Instant modificationDate) {
        this.modificationDate = modificationDate;
    }

    public ClaimStatus getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(ClaimStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    public ClaimStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(ClaimStatus newStatus) {
        this.newStatus = newStatus;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimHistoryDTO)) {
            return false;
        }

        ClaimHistoryDTO claimHistoryDTO = (ClaimHistoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, claimHistoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimHistoryDTO{" +
            "id=" + getId() +
            ", modificationDate='" + getModificationDate() + "'" +
            ", oldStatus='" + getOldStatus() + "'" +
            ", newStatus='" + getNewStatus() + "'" +
            ", comment='" + getComment() + "'" +
            "}";
    }
}
