package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ClaimHistoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ClaimHistory getClaimHistorySample1() {
        return new ClaimHistory().id(1L).comment("comment1");
    }

    public static ClaimHistory getClaimHistorySample2() {
        return new ClaimHistory().id(2L).comment("comment2");
    }

    public static ClaimHistory getClaimHistoryRandomSampleGenerator() {
        return new ClaimHistory().id(longCount.incrementAndGet()).comment(UUID.randomUUID().toString());
    }
}
