package com.satoripop.service.mapper;

import com.satoripop.domain.NotificationChannel;
import com.satoripop.domain.TemplateNotification;
import com.satoripop.service.dto.NotificationChannelDTO;
import com.satoripop.service.dto.TemplateNotificationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link NotificationChannel} and its DTO {@link NotificationChannelDTO}.
 */
@Mapper(componentModel = "spring")
public interface NotificationChannelMapper extends EntityMapper<NotificationChannelDTO, NotificationChannel> {
    @Mapping(target = "templateNotification", source = "templateNotification", qualifiedByName = "templateNotificationId")
    NotificationChannelDTO toDto(NotificationChannel s);

    @Named("templateNotificationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TemplateNotificationDTO toDtoTemplateNotificationId(TemplateNotification templateNotification);
}
