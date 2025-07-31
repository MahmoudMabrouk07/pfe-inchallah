package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ClaimTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ClaimTemplate getClaimTemplateSample1() {
        return new ClaimTemplate().id(1L).name("name1").type("type1");
    }

    public static ClaimTemplate getClaimTemplateSample2() {
        return new ClaimTemplate().id(2L).name("name2").type("type2");
    }

    public static ClaimTemplate getClaimTemplateRandomSampleGenerator() {
        return new ClaimTemplate().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString()).type(UUID.randomUUID().toString());
    }
}
