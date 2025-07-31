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
 * A Organization.
 */
@Entity
@Table(name = "organization")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Organization implements Serializable {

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

    @Column(name = "address")
    private String address;

    @Column(name = "phone_number")
    private String phoneNumber;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "organization")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Set<Customer> customers = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "organization")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Set<Agent> agents = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "organization")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "user", "claimNotifications", "organization", "claims" }, allowSetters = true)
    private Set<Administrator> administrators = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Organization id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Organization name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public Organization type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return this.address;
    }

    public Organization address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public Organization phoneNumber(String phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Set<Customer> getCustomers() {
        return this.customers;
    }

    public void setCustomers(Set<Customer> customers) {
        if (this.customers != null) {
            this.customers.forEach(i -> i.setOrganization(null));
        }
        if (customers != null) {
            customers.forEach(i -> i.setOrganization(this));
        }
        this.customers = customers;
    }

    public Organization customers(Set<Customer> customers) {
        this.setCustomers(customers);
        return this;
    }

    public Organization addCustomer(Customer customer) {
        this.customers.add(customer);
        customer.setOrganization(this);
        return this;
    }

    public Organization removeCustomer(Customer customer) {
        this.customers.remove(customer);
        customer.setOrganization(null);
        return this;
    }

    public Set<Agent> getAgents() {
        return this.agents;
    }

    public void setAgents(Set<Agent> agents) {
        if (this.agents != null) {
            this.agents.forEach(i -> i.setOrganization(null));
        }
        if (agents != null) {
            agents.forEach(i -> i.setOrganization(this));
        }
        this.agents = agents;
    }

    public Organization agents(Set<Agent> agents) {
        this.setAgents(agents);
        return this;
    }

    public Organization addAgent(Agent agent) {
        this.agents.add(agent);
        agent.setOrganization(this);
        return this;
    }

    public Organization removeAgent(Agent agent) {
        this.agents.remove(agent);
        agent.setOrganization(null);
        return this;
    }

    public Set<Administrator> getAdministrators() {
        return this.administrators;
    }

    public void setAdministrators(Set<Administrator> administrators) {
        if (this.administrators != null) {
            this.administrators.forEach(i -> i.setOrganization(null));
        }
        if (administrators != null) {
            administrators.forEach(i -> i.setOrganization(this));
        }
        this.administrators = administrators;
    }

    public Organization administrators(Set<Administrator> administrators) {
        this.setAdministrators(administrators);
        return this;
    }

    public Organization addAdministrator(Administrator administrator) {
        this.administrators.add(administrator);
        administrator.setOrganization(this);
        return this;
    }

    public Organization removeAdministrator(Administrator administrator) {
        this.administrators.remove(administrator);
        administrator.setOrganization(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Organization)) {
            return false;
        }
        return getId() != null && getId().equals(((Organization) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Organization{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", type='" + getType() + "'" +
            ", address='" + getAddress() + "'" +
            ", phoneNumber='" + getPhoneNumber() + "'" +
            "}";
    }
}
