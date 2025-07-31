package com.satoripop.service.mapper;

import static com.satoripop.domain.NotificationChannelTemplateAsserts.*;
import static com.satoripop.domain.NotificationChannelTemplateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NotificationChannelTemplateMapperTest {

    private NotificationChannelTemplateMapper notificationChannelTemplateMapper;

    @BeforeEach
    void setUp() {
        notificationChannelTemplateMapper = new NotificationChannelTemplateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getNotificationChannelTemplateSample1();
        var actual = notificationChannelTemplateMapper.toEntity(notificationChannelTemplateMapper.toDto(expected));
        assertNotificationChannelTemplateAllPropertiesEquals(expected, actual);
    }
}
