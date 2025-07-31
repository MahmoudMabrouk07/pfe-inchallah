package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class NotificationChannelDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(NotificationChannelDTO.class);
        NotificationChannelDTO notificationChannelDTO1 = new NotificationChannelDTO();
        notificationChannelDTO1.setId(1L);
        NotificationChannelDTO notificationChannelDTO2 = new NotificationChannelDTO();
        assertThat(notificationChannelDTO1).isNotEqualTo(notificationChannelDTO2);
        notificationChannelDTO2.setId(notificationChannelDTO1.getId());
        assertThat(notificationChannelDTO1).isEqualTo(notificationChannelDTO2);
        notificationChannelDTO2.setId(2L);
        assertThat(notificationChannelDTO1).isNotEqualTo(notificationChannelDTO2);
        notificationChannelDTO1.setId(null);
        assertThat(notificationChannelDTO1).isNotEqualTo(notificationChannelDTO2);
    }
}
