package com.satoripop.service.mapper;

import static com.satoripop.domain.ClaimHistoryAsserts.*;
import static com.satoripop.domain.ClaimHistoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClaimHistoryMapperTest {

    private ClaimHistoryMapper claimHistoryMapper;

    @BeforeEach
    void setUp() {
        claimHistoryMapper = new ClaimHistoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getClaimHistorySample1();
        var actual = claimHistoryMapper.toEntity(claimHistoryMapper.toDto(expected));
        assertClaimHistoryAllPropertiesEquals(expected, actual);
    }
}
