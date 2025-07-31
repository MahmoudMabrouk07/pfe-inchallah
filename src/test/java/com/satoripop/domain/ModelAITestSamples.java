package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ModelAITestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ModelAI getModelAISample1() {
        return new ModelAI().id(1L).classification("classification1");
    }

    public static ModelAI getModelAISample2() {
        return new ModelAI().id(2L).classification("classification2");
    }

    public static ModelAI getModelAIRandomSampleGenerator() {
        return new ModelAI().id(longCount.incrementAndGet()).classification(UUID.randomUUID().toString());
    }
}
