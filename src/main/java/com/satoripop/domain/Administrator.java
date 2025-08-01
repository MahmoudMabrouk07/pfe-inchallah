package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Administrator.
 */
@Entity
@Table(name = "administrator")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Administrator implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotNull
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotNull
    @Column(name = "email", nullable = false)
    private String email;

    @NotNull
    @Column(name = "cin", nullable = false, unique = true)
    private String cin;

    @NotNull
    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "phone_number")
    private String phoneNumber;

    @NotNull
    @Column(name = "department", nullable = false)
    private String department;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User user;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "administrator")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "notificationChannelTemplates", "claim", "customer", "agent", "administrator" }, allowSetters = true)
    private Set<ClaimNotification> claimNotifications = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "customers", "agents", "administrators" }, allowSetters = true)
    private Organization organization;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "administrator")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "claimTemplate", "documents", "claimNotifications", "customer", "agent", "administrator", "modelAI", "workflowInstances",
        },
        allowSetters = true
    )
    private Set<Claim> claims = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Administrator id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Administrator firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Administrator lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public Administrator email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getPassword() {
        return this.password;
    }

    public Administrator password(String password) {
        this.setPassword(password);
        return this;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public Administrator phoneNumber(String phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return this.department;
    }

    public Administrator department(String department) {
        this.setDepartment(department);
        return this;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Administrator user(User user) {
        this.setUser(user);
        return this;
    }

    public Set<ClaimNotification> getClaimNotifications() {
        return this.claimNotifications;
    }

    public void setClaimNotifications(Set<ClaimNotification> claimNotifications) {
        if (this.claimNotifications != null) {
            this.claimNotifications.forEach(i -> i.setAdministrator(null));
        }
        if (claimNotifications != null) {
            claimNotifications.forEach(i -> i.setAdministrator(this));
        }
        this.claimNotifications = claimNotifications;
    }

    public Administrator claimNotifications(Set<ClaimNotification> claimNotifications) {
        this.setClaimNotifications(claimNotifications);
        return this;
    }

    public Administrator addClaimNotification(ClaimNotification claimNotification) {
        this.claimNotifications.add(claimNotification);
        claimNotification.setAdministrator(this);
        return this;
    }

    public Administrator removeClaimNotification(ClaimNotification claimNotification) {
        this.claimNotifications.remove(claimNotification);
        claimNotification.setAdministrator(null);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public Administrator organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    public Set<Claim> getClaims() {
        return this.claims;
    }

    public void setClaims(Set<Claim> claims) {
        if (this.claims != null) {
            this.claims.forEach(i -> i.setAdministrator(null));
        }
        if (claims != null) {
            claims.forEach(i -> i.setAdministrator(this));
        }
        this.claims = claims;
    }

    public Administrator claims(Set<Claim> claims) {
        this.setClaims(claims);
        return this;
    }

    public Administrator addClaim(Claim claim) {
        this.claims.add(claim);
        claim.setAdministrator(this);
        return this;
    }

    public Administrator removeClaim(Claim claim) {
        this.claims.remove(claim);
        claim.setAdministrator(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Administrator)) {
            return false;
        }
        return getId() != null && getId().equals(((Administrator) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Administrator{" +
            "id=" + getId() +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", email='" + getEmail() + "'" +
            ", cin='" + getCin() + "'" +
            ", password='" + getPassword() + "'" +
            ", phoneNumber='" + getPhoneNumber() + "'" +
            ", department='" + getDepartment() + "'" +
            "}";
    }
}
