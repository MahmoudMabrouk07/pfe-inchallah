package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TemplateNotificationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static TemplateNotification getTemplateNotificationSample1() {
        return new TemplateNotification().id(1L).name("name1").type("type1");
    }

    public static TemplateNotification getTemplateNotificationSample2() {
        return new TemplateNotification().id(2L).name("name2").type("type2");
    }

    public static TemplateNotification getTemplateNotificationRandomSampleGenerator() {
        return new TemplateNotification()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
