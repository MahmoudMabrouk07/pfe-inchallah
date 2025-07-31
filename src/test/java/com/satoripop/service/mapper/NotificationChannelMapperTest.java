package com.satoripop.service.mapper;

import static com.satoripop.domain.NotificationChannelAsserts.*;
import static com.satoripop.domain.NotificationChannelTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NotificationChannelMapperTest {

    private NotificationChannelMapper notificationChannelMapper;

    @BeforeEach
    void setUp() {
        notificationChannelMapper = new NotificationChannelMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getNotificationChannelSample1();
        var actual = notificationChannelMapper.toEntity(notificationChannelMapper.toDto(expected));
        assertNotificationChannelAllPropertiesEquals(expected, actual);
    }
}
