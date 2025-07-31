package com.satoripop.service.mapper;

import static com.satoripop.domain.AdministratorAsserts.*;
import static com.satoripop.domain.AdministratorTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdministratorMapperTest {

    private AdministratorMapper administratorMapper;

    @BeforeEach
    void setUp() {
        administratorMapper = new AdministratorMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAdministratorSample1();
        var actual = administratorMapper.toEntity(administratorMapper.toDto(expected));
        assertAdministratorAllPropertiesEquals(expected, actual);
    }
}
