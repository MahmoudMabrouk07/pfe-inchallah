package com.satoripop.service.mapper;

import com.satoripop.domain.ClaimNotification;
import com.satoripop.domain.NotificationChannel;
import com.satoripop.domain.NotificationChannelTemplate;
import com.satoripop.domain.TemplateNotification;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.service.dto.NotificationChannelDTO;
import com.satoripop.service.dto.NotificationChannelTemplateDTO;
import com.satoripop.service.dto.TemplateNotificationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link NotificationChannelTemplate} and its DTO {@link NotificationChannelTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface NotificationChannelTemplateMapper extends EntityMapper<NotificationChannelTemplateDTO, NotificationChannelTemplate> {
    @Mapping(target = "notificationChannel", source = "notificationChannel", qualifiedByName = "notificationChannelId")
    @Mapping(target = "templateNotification", source = "templateNotification", qualifiedByName = "templateNotificationId")
    @Mapping(target = "claimNotification", source = "claimNotification", qualifiedByName = "claimNotificationId")
    NotificationChannelTemplateDTO toDto(NotificationChannelTemplate s);

    @Named("notificationChannelId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    NotificationChannelDTO toDtoNotificationChannelId(NotificationChannel notificationChannel);

    @Named("templateNotificationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TemplateNotificationDTO toDtoTemplateNotificationId(TemplateNotification templateNotification);

    @Named("claimNotificationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimNotificationDTO toDtoClaimNotificationId(ClaimNotification claimNotification);
}
