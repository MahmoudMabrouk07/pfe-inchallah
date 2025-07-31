package com.satoripop.service.mapper;

import com.satoripop.domain.TemplateNotification;
import com.satoripop.service.dto.TemplateNotificationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TemplateNotification} and its DTO {@link TemplateNotificationDTO}.
 */
@Mapper(componentModel = "spring")
public interface TemplateNotificationMapper extends EntityMapper<TemplateNotificationDTO, TemplateNotification> {}
