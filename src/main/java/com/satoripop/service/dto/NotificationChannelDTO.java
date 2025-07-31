package com.satoripop.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.satoripop.domain.NotificationChannel} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationChannelDTO implements Serializable {

    private Long id;

    @NotNull
    private String notificationType;

    @NotNull
    private String configuration;

    private TemplateNotificationDTO templateNotification;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public String getConfiguration() {
        return configuration;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }

    public TemplateNotificationDTO getTemplateNotification() {
        return templateNotification;
    }

    public void setTemplateNotification(TemplateNotificationDTO templateNotification) {
        this.templateNotification = templateNotification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationChannelDTO)) {
            return false;
        }

        NotificationChannelDTO notificationChannelDTO = (NotificationChannelDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, notificationChannelDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationChannelDTO{" +
            "id=" + getId() +
            ", notificationType='" + getNotificationType() + "'" +
            ", configuration='" + getConfiguration() + "'" +
            ", templateNotification=" + getTemplateNotification() +
            "}";
    }
}
