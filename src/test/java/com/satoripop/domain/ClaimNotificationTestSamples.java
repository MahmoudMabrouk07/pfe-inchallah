package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ClaimNotificationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ClaimNotification getClaimNotificationSample1() {
        return new ClaimNotification().id(1L).message("message1").type("type1");
    }

    public static ClaimNotification getClaimNotificationSample2() {
        return new ClaimNotification().id(2L).message("message2").type("type2");
    }

    public static ClaimNotification getClaimNotificationRandomSampleGenerator() {
        return new ClaimNotification()
            .id(longCount.incrementAndGet())
            .message(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
