package com.satoripop.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.NotificationChannelTemplate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannelTemplateDTO implements Serializable {

    private Long id;

    private Long notificationId;

    private Long channelNotificationId;

    private NotificationChannelDTO notificationChannel;

    private TemplateNotificationDTO templateNotification;

    private ClaimNotificationDTO claimNotification;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public Long getChannelNotificationId() {
        return channelNotificationId;
    }

    public void setChannelNotificationId(Long channelNotificationId) {
        this.channelNotificationId = channelNotificationId;
    }

    public NotificationChannelDTO getNotificationChannel() {
        return notificationChannel;
    }

    public void setNotificationChannel(NotificationChannelDTO notificationChannel) {
        this.notificationChannel = notificationChannel;
    }

    public TemplateNotificationDTO getTemplateNotification() {
        return templateNotification;
    }

    public void setTemplateNotification(TemplateNotificationDTO templateNotification) {
        this.templateNotification = templateNotification;
    }

    public ClaimNotificationDTO getClaimNotification() {
        return claimNotification;
    }

    public void setClaimNotification(ClaimNotificationDTO claimNotification) {
        this.claimNotification = claimNotification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationChannelTemplateDTO)) {
            return false;
        }

        NotificationChannelTemplateDTO notificationChannelTemplateDTO = (NotificationChannelTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, notificationChannelTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannelTemplateDTO{" +
            "id=" + getId() +
            ", notificationId=" + getNotificationId() +
            ", channelNotificationId=" + getChannelNotificationId() +
            ", notificationChannel=" + getNotificationChannel() +
            ", templateNotification=" + getTemplateNotification() +
            ", claimNotification=" + getClaimNotification() +
            "}";
    }
}
