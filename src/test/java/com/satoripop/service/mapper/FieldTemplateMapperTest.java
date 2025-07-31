package com.satoripop.service.mapper;

import static com.satoripop.domain.FieldTemplateAsserts.*;
import static com.satoripop.domain.FieldTemplateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FieldTemplateMapperTest {

    private FieldTemplateMapper fieldTemplateMapper;

    @BeforeEach
    void setUp() {
        fieldTemplateMapper = new FieldTemplateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFieldTemplateSample1();
        var actual = fieldTemplateMapper.toEntity(fieldTemplateMapper.toDto(expected));
        assertFieldTemplateAllPropertiesEquals(expected, actual);
    }
}
