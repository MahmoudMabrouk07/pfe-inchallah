package com.satoripop.service.mapper;

import static com.satoripop.domain.ModelAIAsserts.*;
import static com.satoripop.domain.ModelAITestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ModelAIMapperTest {

    private ModelAIMapper modelAIMapper;

    @BeforeEach
    void setUp() {
        modelAIMapper = new ModelAIMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getModelAISample1();
        var actual = modelAIMapper.toEntity(modelAIMapper.toDto(expected));
        assertModelAIAllPropertiesEquals(expected, actual);
    }
}
