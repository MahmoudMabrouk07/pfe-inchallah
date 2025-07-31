package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ClaimTemplate.
 */
@Entity
@Table(name = "claim_template")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClaimTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "type", nullable = false)
    private String type;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "claimTemplate")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "claimTemplate" }, allowSetters = true)
    private Set<FieldTemplate> fieldTemplates = new HashSet<>();

    @JsonIgnoreProperties(
        value = {
            "claimTemplate", "documents", "claimNotifications", "customer", "agent", "administrator", "modelAI", "workflowInstances",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "claimTemplate")
    private Claim claim;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ClaimTemplate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public ClaimTemplate name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public ClaimTemplate type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Set<FieldTemplate> getFieldTemplates() {
        return this.fieldTemplates;
    }

    public void setFieldTemplates(Set<FieldTemplate> fieldTemplates) {
        if (this.fieldTemplates != null) {
            this.fieldTemplates.forEach(i -> i.setClaimTemplate(null));
        }
        if (fieldTemplates != null) {
            fieldTemplates.forEach(i -> i.setClaimTemplate(this));
        }
        this.fieldTemplates = fieldTemplates;
    }

    public ClaimTemplate fieldTemplates(Set<FieldTemplate> fieldTemplates) {
        this.setFieldTemplates(fieldTemplates);
        return this;
    }

    public ClaimTemplate addFieldTemplate(FieldTemplate fieldTemplate) {
        this.fieldTemplates.add(fieldTemplate);
        fieldTemplate.setClaimTemplate(this);
        return this;
    }

    public ClaimTemplate removeFieldTemplate(FieldTemplate fieldTemplate) {
        this.fieldTemplates.remove(fieldTemplate);
        fieldTemplate.setClaimTemplate(null);
        return this;
    }

    public Claim getClaim() {
        return this.claim;
    }

    public void setClaim(Claim claim) {
        if (this.claim != null) {
            this.claim.setClaimTemplate(null);
        }
        if (claim != null) {
            claim.setClaimTemplate(this);
        }
        this.claim = claim;
    }

    public ClaimTemplate claim(Claim claim) {
        this.setClaim(claim);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClaimTemplate)) {
            return false;
        }
        return getId() != null && getId().equals(((ClaimTemplate) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClaimTemplate{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", type='" + getType() + "'" +
            "}";
    }
}
