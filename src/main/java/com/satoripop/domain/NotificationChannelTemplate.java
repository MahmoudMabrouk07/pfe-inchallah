package com.satoripop.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A NotificationChannelTemplate.
 */
@Entity
@Table(name = "notification_channel_template")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannelTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "notification_id")
    private Long notificationId;

    @Column(name = "channel_notification_id")
    private Long channelNotificationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "templateNotification", "notificationChannelTemplates" }, allowSetters = true)
    private NotificationChannel notificationChannel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "notificationChannels", "notificationChannelTemplates" }, allowSetters = true)
    private TemplateNotification templateNotification;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "notificationChannelTemplates", "claim", "customer", "agent", "administrator" }, allowSetters = true)
    private ClaimNotification claimNotification;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public NotificationChannelTemplate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNotificationId() {
        return this.notificationId;
    }

    public NotificationChannelTemplate notificationId(Long notificationId) {
        this.setNotificationId(notificationId);
        return this;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public Long getChannelNotificationId() {
        return this.channelNotificationId;
    }

    public NotificationChannelTemplate channelNotificationId(Long channelNotificationId) {
        this.setChannelNotificationId(channelNotificationId);
        return this;
    }

    public void setChannelNotificationId(Long channelNotificationId) {
        this.channelNotificationId = channelNotificationId;
    }

    public NotificationChannel getNotificationChannel() {
        return this.notificationChannel;
    }

    public void setNotificationChannel(NotificationChannel notificationChannel) {
        this.notificationChannel = notificationChannel;
    }

    public NotificationChannelTemplate notificationChannel(NotificationChannel notificationChannel) {
        this.setNotificationChannel(notificationChannel);
        return this;
    }

    public TemplateNotification getTemplateNotification() {
        return this.templateNotification;
    }

    public void setTemplateNotification(TemplateNotification templateNotification) {
        this.templateNotification = templateNotification;
    }

    public NotificationChannelTemplate templateNotification(TemplateNotification templateNotification) {
        this.setTemplateNotification(templateNotification);
        return this;
    }

    public ClaimNotification getClaimNotification() {
        return this.claimNotification;
    }

    public void setClaimNotification(ClaimNotification claimNotification) {
        this.claimNotification = claimNotification;
    }

    public NotificationChannelTemplate claimNotification(ClaimNotification claimNotification) {
        this.setClaimNotification(claimNotification);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationChannelTemplate)) {
            return false;
        }
        return getId() != null && getId().equals(((NotificationChannelTemplate) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannelTemplate{" +
            "id=" + getId() +
            ", notificationId=" + getNotificationId() +
            ", channelNotificationId=" + getChannelNotificationId() +
            "}";
    }
}
