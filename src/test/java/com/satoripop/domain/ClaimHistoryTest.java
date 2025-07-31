package com.satoripop.domain;

import static com.satoripop.domain.ClaimHistoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClaimHistoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimHistory.class);
        ClaimHistory claimHistory1 = getClaimHistorySample1();
        ClaimHistory claimHistory2 = new ClaimHistory();
        assertThat(claimHistory1).isNotEqualTo(claimHistory2);

        claimHistory2.setId(claimHistory1.getId());
        assertThat(claimHistory1).isEqualTo(claimHistory2);

        claimHistory2 = getClaimHistorySample2();
        assertThat(claimHistory1).isNotEqualTo(claimHistory2);
    }
}
