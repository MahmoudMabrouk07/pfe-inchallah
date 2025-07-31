package com.satoripop.domain;

import static com.satoripop.domain.NotificationChannelTemplateTestSamples.*;
import static com.satoripop.domain.NotificationChannelTestSamples.*;
import static com.satoripop.domain.TemplateNotificationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class NotificationChannelTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(NotificationChannel.class);
        NotificationChannel notificationChannel1 = getNotificationChannelSample1();
        NotificationChannel notificationChannel2 = new NotificationChannel();
        assertThat(notificationChannel1).isNotEqualTo(notificationChannel2);

        notificationChannel2.setId(notificationChannel1.getId());
        assertThat(notificationChannel1).isEqualTo(notificationChannel2);

        notificationChannel2 = getNotificationChannelSample2();
        assertThat(notificationChannel1).isNotEqualTo(notificationChannel2);
    }

    @Test
    void templateNotificationTest() {
        NotificationChannel notificationChannel = getNotificationChannelRandomSampleGenerator();
        TemplateNotification templateNotificationBack = getTemplateNotificationRandomSampleGenerator();

        notificationChannel.setTemplateNotification(templateNotificationBack);
        assertThat(notificationChannel.getTemplateNotification()).isEqualTo(templateNotificationBack);

        notificationChannel.templateNotification(null);
        assertThat(notificationChannel.getTemplateNotification()).isNull();
    }

    @Test
    void notificationChannelTemplateTest() {
        NotificationChannel notificationChannel = getNotificationChannelRandomSampleGenerator();
        NotificationChannelTemplate notificationChannelTemplateBack = getNotificationChannelTemplateRandomSampleGenerator();

        notificationChannel.addNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(notificationChannel.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getNotificationChannel()).isEqualTo(notificationChannel);

        notificationChannel.removeNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(notificationChannel.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getNotificationChannel()).isNull();

        notificationChannel.notificationChannelTemplates(new HashSet<>(Set.of(notificationChannelTemplateBack)));
        assertThat(notificationChannel.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getNotificationChannel()).isEqualTo(notificationChannel);

        notificationChannel.setNotificationChannelTemplates(new HashSet<>());
        assertThat(notificationChannel.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getNotificationChannel()).isNull();
    }
}
