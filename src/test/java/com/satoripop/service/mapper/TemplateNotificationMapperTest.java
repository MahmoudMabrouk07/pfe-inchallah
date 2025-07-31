package com.satoripop.service.mapper;

import static com.satoripop.domain.TemplateNotificationAsserts.*;
import static com.satoripop.domain.TemplateNotificationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TemplateNotificationMapperTest {

    private TemplateNotificationMapper templateNotificationMapper;

    @BeforeEach
    void setUp() {
        templateNotificationMapper = new TemplateNotificationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTemplateNotificationSample1();
        var actual = templateNotificationMapper.toEntity(templateNotificationMapper.toDto(expected));
        assertTemplateNotificationAllPropertiesEquals(expected, actual);
    }
}
