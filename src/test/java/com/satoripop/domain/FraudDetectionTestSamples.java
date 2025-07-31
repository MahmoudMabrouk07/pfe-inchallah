package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FraudDetectionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static FraudDetection getFraudDetectionSample1() {
        return new FraudDetection().id(1L).model(1L).riskLevel("riskLevel1").details("details1");
    }

    public static FraudDetection getFraudDetectionSample2() {
        return new FraudDetection().id(2L).model(2L).riskLevel("riskLevel2").details("details2");
    }

    public static FraudDetection getFraudDetectionRandomSampleGenerator() {
        return new FraudDetection()
            .id(longCount.incrementAndGet())
            .model(longCount.incrementAndGet())
            .riskLevel(UUID.randomUUID().toString())
            .details(UUID.randomUUID().toString());
    }
}
