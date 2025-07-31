package com.satoripop.service.mapper;

import static com.satoripop.domain.GateAsserts.*;
import static com.satoripop.domain.GateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GateMapperTest {

    private GateMapper gateMapper;

    @BeforeEach
    void setUp() {
        gateMapper = new GateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getGateSample1();
        var actual = gateMapper.toEntity(gateMapper.toDto(expected));
        assertGateAllPropertiesEquals(expected, actual);
    }
}
