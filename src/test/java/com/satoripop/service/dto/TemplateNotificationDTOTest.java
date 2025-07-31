package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TemplateNotificationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TemplateNotificationDTO.class);
        TemplateNotificationDTO templateNotificationDTO1 = new TemplateNotificationDTO();
        templateNotificationDTO1.setId(1L);
        TemplateNotificationDTO templateNotificationDTO2 = new TemplateNotificationDTO();
        assertThat(templateNotificationDTO1).isNotEqualTo(templateNotificationDTO2);
        templateNotificationDTO2.setId(templateNotificationDTO1.getId());
        assertThat(templateNotificationDTO1).isEqualTo(templateNotificationDTO2);
        templateNotificationDTO2.setId(2L);
        assertThat(templateNotificationDTO1).isNotEqualTo(templateNotificationDTO2);
        templateNotificationDTO1.setId(null);
        assertThat(templateNotificationDTO1).isNotEqualTo(templateNotificationDTO2);
    }
}
