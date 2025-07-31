package com.satoripop.service.mapper;

import static com.satoripop.domain.ClaimTemplateAsserts.*;
import static com.satoripop.domain.ClaimTemplateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClaimTemplateMapperTest {

    private ClaimTemplateMapper claimTemplateMapper;

    @BeforeEach
    void setUp() {
        claimTemplateMapper = new ClaimTemplateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getClaimTemplateSample1();
        var actual = claimTemplateMapper.toEntity(claimTemplateMapper.toDto(expected));
        assertClaimTemplateAllPropertiesEquals(expected, actual);
    }
}
