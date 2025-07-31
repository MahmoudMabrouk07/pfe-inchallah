package com.satoripop.service.mapper;

import static com.satoripop.domain.ClaimNotificationAsserts.*;
import static com.satoripop.domain.ClaimNotificationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClaimNotificationMapperTest {

    private ClaimNotificationMapper claimNotificationMapper;

    @BeforeEach
    void setUp() {
        claimNotificationMapper = new ClaimNotificationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getClaimNotificationSample1();
        var actual = claimNotificationMapper.toEntity(claimNotificationMapper.toDto(expected));
        assertClaimNotificationAllPropertiesEquals(expected, actual);
    }
}
