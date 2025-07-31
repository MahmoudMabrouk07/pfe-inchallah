package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClaimHistoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimHistoryDTO.class);
        ClaimHistoryDTO claimHistoryDTO1 = new ClaimHistoryDTO();
        claimHistoryDTO1.setId(1L);
        ClaimHistoryDTO claimHistoryDTO2 = new ClaimHistoryDTO();
        assertThat(claimHistoryDTO1).isNotEqualTo(claimHistoryDTO2);
        claimHistoryDTO2.setId(claimHistoryDTO1.getId());
        assertThat(claimHistoryDTO1).isEqualTo(claimHistoryDTO2);
        claimHistoryDTO2.setId(2L);
        assertThat(claimHistoryDTO1).isNotEqualTo(claimHistoryDTO2);
        claimHistoryDTO1.setId(null);
        assertThat(claimHistoryDTO1).isNotEqualTo(claimHistoryDTO2);
    }
}
