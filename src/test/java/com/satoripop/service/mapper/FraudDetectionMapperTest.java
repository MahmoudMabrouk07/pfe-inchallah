package com.satoripop.service.mapper;

import static com.satoripop.domain.FraudDetectionAsserts.*;
import static com.satoripop.domain.FraudDetectionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FraudDetectionMapperTest {

    private FraudDetectionMapper fraudDetectionMapper;

    @BeforeEach
    void setUp() {
        fraudDetectionMapper = new FraudDetectionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFraudDetectionSample1();
        var actual = fraudDetectionMapper.toEntity(fraudDetectionMapper.toDto(expected));
        assertFraudDetectionAllPropertiesEquals(expected, actual);
    }
}
