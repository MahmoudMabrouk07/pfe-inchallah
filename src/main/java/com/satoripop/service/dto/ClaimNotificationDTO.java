package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.ClaimNotification} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimNotificationDTO implements Serializable {

    private Long id;

    @NotNull
    private String message;

    @NotNull
    private Instant sentDate;

    @NotNull
    private String type;

    private ClaimDTO claim;

    private CustomerDTO customer;

    private AgentDTO agent;

    private AdministratorDTO administrator;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Instant getSentDate() {
        return sentDate;
    }

    public void setSentDate(Instant sentDate) {
        this.sentDate = sentDate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ClaimDTO getClaim() {
        return claim;
    }

    public void setClaim(ClaimDTO claim) {
        this.claim = claim;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public AgentDTO getAgent() {
        return agent;
    }

    public void setAgent(AgentDTO agent) {
        this.agent = agent;
    }

    public AdministratorDTO getAdministrator() {
        return administrator;
    }

    public void setAdministrator(AdministratorDTO administrator) {
        this.administrator = administrator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimNotificationDTO)) {
            return false;
        }

        ClaimNotificationDTO claimNotificationDTO = (ClaimNotificationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, claimNotificationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimNotificationDTO{" +
            "id=" + getId() +
            ", message='" + getMessage() + "'" +
            ", sentDate='" + getSentDate() + "'" +
            ", type='" + getType() + "'" +
            ", claim=" + getClaim() +
            ", customer=" + getCustomer() +
            ", agent=" + getAgent() +
            ", administrator=" + getAdministrator() +
            "}";
    }
}
