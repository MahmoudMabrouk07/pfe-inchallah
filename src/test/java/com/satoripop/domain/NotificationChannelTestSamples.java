package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class NotificationChannelTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static NotificationChannel getNotificationChannelSample1() {
        return new NotificationChannel().id(1L).notificationType("notificationType1").configuration("configuration1");
    }

    public static NotificationChannel getNotificationChannelSample2() {
        return new NotificationChannel().id(2L).notificationType("notificationType2").configuration("configuration2");
    }

    public static NotificationChannel getNotificationChannelRandomSampleGenerator() {
        return new NotificationChannel()
            .id(longCount.incrementAndGet())
            .notificationType(UUID.randomUUID().toString())
            .configuration(UUID.randomUUID().toString());
    }
}
