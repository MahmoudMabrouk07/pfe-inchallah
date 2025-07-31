package com.satoripop.domain;

import static com.satoripop.domain.NotificationChannelTemplateTestSamples.*;
import static com.satoripop.domain.NotificationChannelTestSamples.*;
import static com.satoripop.domain.TemplateNotificationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TemplateNotificationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TemplateNotification.class);
        TemplateNotification templateNotification1 = getTemplateNotificationSample1();
        TemplateNotification templateNotification2 = new TemplateNotification();
        assertThat(templateNotification1).isNotEqualTo(templateNotification2);

        templateNotification2.setId(templateNotification1.getId());
        assertThat(templateNotification1).isEqualTo(templateNotification2);

        templateNotification2 = getTemplateNotificationSample2();
        assertThat(templateNotification1).isNotEqualTo(templateNotification2);
    }

    @Test
    void notificationChannelTest() {
        TemplateNotification templateNotification = getTemplateNotificationRandomSampleGenerator();
        NotificationChannel notificationChannelBack = getNotificationChannelRandomSampleGenerator();

        templateNotification.addNotificationChannel(notificationChannelBack);
        assertThat(templateNotification.getNotificationChannels()).containsOnly(notificationChannelBack);
        assertThat(notificationChannelBack.getTemplateNotification()).isEqualTo(templateNotification);

        templateNotification.removeNotificationChannel(notificationChannelBack);
        assertThat(templateNotification.getNotificationChannels()).doesNotContain(notificationChannelBack);
        assertThat(notificationChannelBack.getTemplateNotification()).isNull();

        templateNotification.notificationChannels(new HashSet<>(Set.of(notificationChannelBack)));
        assertThat(templateNotification.getNotificationChannels()).containsOnly(notificationChannelBack);
        assertThat(notificationChannelBack.getTemplateNotification()).isEqualTo(templateNotification);

        templateNotification.setNotificationChannels(new HashSet<>());
        assertThat(templateNotification.getNotificationChannels()).doesNotContain(notificationChannelBack);
        assertThat(notificationChannelBack.getTemplateNotification()).isNull();
    }

    @Test
    void notificationChannelTemplateTest() {
        TemplateNotification templateNotification = getTemplateNotificationRandomSampleGenerator();
        NotificationChannelTemplate notificationChannelTemplateBack = getNotificationChannelTemplateRandomSampleGenerator();

        templateNotification.addNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(templateNotification.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getTemplateNotification()).isEqualTo(templateNotification);

        templateNotification.removeNotificationChannelTemplate(notificationChannelTemplateBack);
        assertThat(templateNotification.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getTemplateNotification()).isNull();

        templateNotification.notificationChannelTemplates(new HashSet<>(Set.of(notificationChannelTemplateBack)));
        assertThat(templateNotification.getNotificationChannelTemplates()).containsOnly(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getTemplateNotification()).isEqualTo(templateNotification);

        templateNotification.setNotificationChannelTemplates(new HashSet<>());
        assertThat(templateNotification.getNotificationChannelTemplates()).doesNotContain(notificationChannelTemplateBack);
        assertThat(notificationChannelTemplateBack.getTemplateNotification()).isNull();
    }
}
