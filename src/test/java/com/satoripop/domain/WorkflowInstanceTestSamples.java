package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WorkflowInstanceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static WorkflowInstance getWorkflowInstanceSample1() {
        return new WorkflowInstance().id(1L).currentStep("currentStep1").description("description1");
    }

    public static WorkflowInstance getWorkflowInstanceSample2() {
        return new WorkflowInstance().id(2L).currentStep("currentStep2").description("description2");
    }

    public static WorkflowInstance getWorkflowInstanceRandomSampleGenerator() {
        return new WorkflowInstance()
            .id(longCount.incrementAndGet())
            .currentStep(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
