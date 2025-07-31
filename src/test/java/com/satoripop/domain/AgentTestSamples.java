package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Agent getAgentSample1() {
        return new Agent()
            .id(1L)
            .firstName("firstName1")
            .lastName("lastName1")
            .email("email1")
            .password("password1")
            .phoneNumber("phoneNumber1")
            .role("role1");
    }

    public static Agent getAgentSample2() {
        return new Agent()
            .id(2L)
            .firstName("firstName2")
            .lastName("lastName2")
            .email("email2")
            .password("password2")
            .phoneNumber("phoneNumber2")
            .role("role2");
    }

    public static Agent getAgentRandomSampleGenerator() {
        return new Agent()
            .id(longCount.incrementAndGet())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .password(UUID.randomUUID().toString())
            .phoneNumber(UUID.randomUUID().toString())
            .role(UUID.randomUUID().toString());
    }
}
