package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class NotificationChannelTemplateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(NotificationChannelTemplateDTO.class);
        NotificationChannelTemplateDTO notificationChannelTemplateDTO1 = new NotificationChannelTemplateDTO();
        notificationChannelTemplateDTO1.setId(1L);
        NotificationChannelTemplateDTO notificationChannelTemplateDTO2 = new NotificationChannelTemplateDTO();
        assertThat(notificationChannelTemplateDTO1).isNotEqualTo(notificationChannelTemplateDTO2);
        notificationChannelTemplateDTO2.setId(notificationChannelTemplateDTO1.getId());
        assertThat(notificationChannelTemplateDTO1).isEqualTo(notificationChannelTemplateDTO2);
        notificationChannelTemplateDTO2.setId(2L);
        assertThat(notificationChannelTemplateDTO1).isNotEqualTo(notificationChannelTemplateDTO2);
        notificationChannelTemplateDTO1.setId(null);
        assertThat(notificationChannelTemplateDTO1).isNotEqualTo(notificationChannelTemplateDTO2);
    }
}
