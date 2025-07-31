package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AdministratorTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Administrator getAdministratorSample1() {
        return new Administrator()
            .id(1L)
            .firstName("firstName1")
            .lastName("lastName1")
            .email("email1")
            .password("password1")
            .phoneNumber("phoneNumber1")
            .department("department1");
    }

    public static Administrator getAdministratorSample2() {
        return new Administrator()
            .id(2L)
            .firstName("firstName2")
            .lastName("lastName2")
            .email("email2")
            .password("password2")
            .phoneNumber("phoneNumber2")
            .department("department2");
    }

    public static Administrator getAdministratorRandomSampleGenerator() {
        return new Administrator()
            .id(longCount.incrementAndGet())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .password(UUID.randomUUID().toString())
            .phoneNumber(UUID.randomUUID().toString())
            .department(UUID.randomUUID().toString());
    }
}
