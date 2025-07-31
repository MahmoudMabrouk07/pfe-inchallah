package com.satoripop.domain;

import static com.satoripop.domain.ClaimNotificationTestSamples.*;
import static com.satoripop.domain.NotificationChannelTemplateTestSamples.*;
import static com.satoripop.domain.NotificationChannelTestSamples.*;
import static com.satoripop.domain.TemplateNotificationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class NotificationChannelTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(NotificationChannelTemplate.class);
        NotificationChannelTemplate notificationChannelTemplate1 = getNotificationChannelTemplateSample1();
        NotificationChannelTemplate notificationChannelTemplate2 = new NotificationChannelTemplate();
        assertThat(notificationChannelTemplate1).isNotEqualTo(notificationChannelTemplate2);

        notificationChannelTemplate2.setId(notificationChannelTemplate1.getId());
        assertThat(notificationChannelTemplate1).isEqualTo(notificationChannelTemplate2);

        notificationChannelTemplate2 = getNotificationChannelTemplateSample2();
        assertThat(notificationChannelTemplate1).isNotEqualTo(notificationChannelTemplate2);
    }

    @Test
    void notificationChannelTest() {
        NotificationChannelTemplate notificationChannelTemplate = getNotificationChannelTemplateRandomSampleGenerator();
        NotificationChannel notificationChannelBack = getNotificationChannelRandomSampleGenerator();

        notificationChannelTemplate.setNotificationChannel(notificationChannelBack);
        assertThat(notificationChannelTemplate.getNotificationChannel()).isEqualTo(notificationChannelBack);

        notificationChannelTemplate.notificationChannel(null);
        assertThat(notificationChannelTemplate.getNotificationChannel()).isNull();
    }

    @Test
    void templateNotificationTest() {
        NotificationChannelTemplate notificationChannelTemplate = getNotificationChannelTemplateRandomSampleGenerator();
        TemplateNotification templateNotificationBack = getTemplateNotificationRandomSampleGenerator();

        notificationChannelTemplate.setTemplateNotification(templateNotificationBack);
        assertThat(notificationChannelTemplate.getTemplateNotification()).isEqualTo(templateNotificationBack);

        notificationChannelTemplate.templateNotification(null);
        assertThat(notificationChannelTemplate.getTemplateNotification()).isNull();
    }

    @Test
    void claimNotificationTest() {
        NotificationChannelTemplate notificationChannelTemplate = getNotificationChannelTemplateRandomSampleGenerator();
        ClaimNotification claimNotificationBack = getClaimNotificationRandomSampleGenerator();

        notificationChannelTemplate.setClaimNotification(claimNotificationBack);
        assertThat(notificationChannelTemplate.getClaimNotification()).isEqualTo(claimNotificationBack);

        notificationChannelTemplate.claimNotification(null);
        assertThat(notificationChannelTemplate.getClaimNotification()).isNull();
    }
}
