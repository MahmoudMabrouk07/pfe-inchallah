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
 * A TemplateNotification.
 */
@Entity
@Table(name = "template_notification")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TemplateNotification implements Serializable {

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "templateNotification")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "templateNotification", "notificationChannelTemplates" }, allowSetters = true)
    private Set<NotificationChannel> notificationChannels = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "templateNotification")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "notificationChannel", "templateNotification", "claimNotification" }, allowSetters = true)
    private Set<NotificationChannelTemplate> notificationChannelTemplates = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TemplateNotification id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public TemplateNotification name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public TemplateNotification type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Set<NotificationChannel> getNotificationChannels() {
        return this.notificationChannels;
    }

    public void setNotificationChannels(Set<NotificationChannel> notificationChannels) {
        if (this.notificationChannels != null) {
            this.notificationChannels.forEach(i -> i.setTemplateNotification(null));
        }
        if (notificationChannels != null) {
            notificationChannels.forEach(i -> i.setTemplateNotification(this));
        }
        this.notificationChannels = notificationChannels;
    }

    public TemplateNotification notificationChannels(Set<NotificationChannel> notificationChannels) {
        this.setNotificationChannels(notificationChannels);
        return this;
    }

    public TemplateNotification addNotificationChannel(NotificationChannel notificationChannel) {
        this.notificationChannels.add(notificationChannel);
        notificationChannel.setTemplateNotification(this);
        return this;
    }

    public TemplateNotification removeNotificationChannel(NotificationChannel notificationChannel) {
        this.notificationChannels.remove(notificationChannel);
        notificationChannel.setTemplateNotification(null);
        return this;
    }

    public Set<NotificationChannelTemplate> getNotificationChannelTemplates() {
        return this.notificationChannelTemplates;
    }

    public void setNotificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        if (this.notificationChannelTemplates != null) {
            this.notificationChannelTemplates.forEach(i -> i.setTemplateNotification(null));
        }
        if (notificationChannelTemplates != null) {
            notificationChannelTemplates.forEach(i -> i.setTemplateNotification(this));
        }
        this.notificationChannelTemplates = notificationChannelTemplates;
    }

    public TemplateNotification notificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        this.setNotificationChannelTemplates(notificationChannelTemplates);
        return this;
    }

    public TemplateNotification addNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.add(notificationChannelTemplate);
        notificationChannelTemplate.setTemplateNotification(this);
        return this;
    }

    public TemplateNotification removeNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.remove(notificationChannelTemplate);
        notificationChannelTemplate.setTemplateNotification(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TemplateNotification)) {
            return false;
        }
        return getId() != null && getId().equals(((TemplateNotification) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TemplateNotification{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", type='" + getType() + "'" +
            "}";
    }
}
