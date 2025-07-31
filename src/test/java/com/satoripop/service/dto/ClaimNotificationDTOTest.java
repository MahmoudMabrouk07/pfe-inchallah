package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClaimNotificationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimNotificationDTO.class);
        ClaimNotificationDTO claimNotificationDTO1 = new ClaimNotificationDTO();
        claimNotificationDTO1.setId(1L);
        ClaimNotificationDTO claimNotificationDTO2 = new ClaimNotificationDTO();
        assertThat(claimNotificationDTO1).isNotEqualTo(claimNotificationDTO2);
        claimNotificationDTO2.setId(claimNotificationDTO1.getId());
        assertThat(claimNotificationDTO1).isEqualTo(claimNotificationDTO2);
        claimNotificationDTO2.setId(2L);
        assertThat(claimNotificationDTO1).isNotEqualTo(claimNotificationDTO2);
        claimNotificationDTO1.setId(null);
        assertThat(claimNotificationDTO1).isNotEqualTo(claimNotificationDTO2);
    }
}
