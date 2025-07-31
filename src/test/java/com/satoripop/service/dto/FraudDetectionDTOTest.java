package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FraudDetectionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FraudDetectionDTO.class);
        FraudDetectionDTO fraudDetectionDTO1 = new FraudDetectionDTO();
        fraudDetectionDTO1.setId(1L);
        FraudDetectionDTO fraudDetectionDTO2 = new FraudDetectionDTO();
        assertThat(fraudDetectionDTO1).isNotEqualTo(fraudDetectionDTO2);
        fraudDetectionDTO2.setId(fraudDetectionDTO1.getId());
        assertThat(fraudDetectionDTO1).isEqualTo(fraudDetectionDTO2);
        fraudDetectionDTO2.setId(2L);
        assertThat(fraudDetectionDTO1).isNotEqualTo(fraudDetectionDTO2);
        fraudDetectionDTO1.setId(null);
        assertThat(fraudDetectionDTO1).isNotEqualTo(fraudDetectionDTO2);
    }
}
