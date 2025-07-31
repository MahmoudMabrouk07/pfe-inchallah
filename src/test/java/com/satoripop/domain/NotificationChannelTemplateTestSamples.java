package com.satoripop.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class NotificationChannelTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static NotificationChannelTemplate getNotificationChannelTemplateSample1() {
        return new NotificationChannelTemplate().id(1L).notificationId(1L).channelNotificationId(1L);
    }

    public static NotificationChannelTemplate getNotificationChannelTemplateSample2() {
        return new NotificationChannelTemplate().id(2L).notificationId(2L).channelNotificationId(2L);
    }

    public static NotificationChannelTemplate getNotificationChannelTemplateRandomSampleGenerator() {
        return new NotificationChannelTemplate()
            .id(longCount.incrementAndGet())
            .notificationId(longCount.incrementAndGet())
            .channelNotificationId(longCount.incrementAndGet());
    }
}
