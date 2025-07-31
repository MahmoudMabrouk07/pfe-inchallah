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
 * A NotificationChannel.
 */
@Entity
@Table(name = "notification_channel")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "notification_type", nullable = false)
    private String notificationType;

    @NotNull
    @Column(name = "configuration", nullable = false)
    private String configuration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "notificationChannels", "notificationChannelTemplates" }, allowSetters = true)
    private TemplateNotification templateNotification;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "notificationChannel")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "notificationChannel", "templateNotification", "claimNotification" }, allowSetters = true)
    private Set<NotificationChannelTemplate> notificationChannelTemplates = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public NotificationChannel id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNotificationType() {
        return this.notificationType;
    }

    public NotificationChannel notificationType(String notificationType) {
        this.setNotificationType(notificationType);
        return this;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public String getConfiguration() {
        return this.configuration;
    }

    public NotificationChannel configuration(String configuration) {
        this.setConfiguration(configuration);
        return this;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }

    public TemplateNotification getTemplateNotification() {
        return this.templateNotification;
    }

    public void setTemplateNotification(TemplateNotification templateNotification) {
        this.templateNotification = templateNotification;
    }

    public NotificationChannel templateNotification(TemplateNotification templateNotification) {
        this.setTemplateNotification(templateNotification);
        return this;
    }

    public Set<NotificationChannelTemplate> getNotificationChannelTemplates() {
        return this.notificationChannelTemplates;
    }

    public void setNotificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        if (this.notificationChannelTemplates != null) {
            this.notificationChannelTemplates.forEach(i -> i.setNotificationChannel(null));
        }
        if (notificationChannelTemplates != null) {
            notificationChannelTemplates.forEach(i -> i.setNotificationChannel(this));
        }
        this.notificationChannelTemplates = notificationChannelTemplates;
    }

    public NotificationChannel notificationChannelTemplates(Set<NotificationChannelTemplate> notificationChannelTemplates) {
        this.setNotificationChannelTemplates(notificationChannelTemplates);
        return this;
    }

    public NotificationChannel addNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.add(notificationChannelTemplate);
        notificationChannelTemplate.setNotificationChannel(this);
        return this;
    }

    public NotificationChannel removeNotificationChannelTemplate(NotificationChannelTemplate notificationChannelTemplate) {
        this.notificationChannelTemplates.remove(notificationChannelTemplate);
        notificationChannelTemplate.setNotificationChannel(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationChannel)) {
            return false;
        }
        return getId() != null && getId().equals(((NotificationChannel) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannel{" +
            "id=" + getId() +
            ", notificationType='" + getNotificationType() + "'" +
            ", configuration='" + getConfiguration() + "'" +
            "}";
    }
}
