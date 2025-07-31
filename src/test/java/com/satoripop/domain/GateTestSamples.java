package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class GateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Gate getGateSample1() {
        return new Gate().id(1L).condition("condition1").actionSiVrai("actionSiVrai1").actionSiFaux("actionSiFaux1");
    }

    public static Gate getGateSample2() {
        return new Gate().id(2L).condition("condition2").actionSiVrai("actionSiVrai2").actionSiFaux("actionSiFaux2");
    }

    public static Gate getGateRandomSampleGenerator() {
        return new Gate()
            .id(longCount.incrementAndGet())
            .condition(UUID.randomUUID().toString())
            .actionSiVrai(UUID.randomUUID().toString())
            .actionSiFaux(UUID.randomUUID().toString());
    }
}
