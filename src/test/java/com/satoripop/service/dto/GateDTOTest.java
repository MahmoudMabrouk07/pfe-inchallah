package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(GateDTO.class);
        GateDTO gateDTO1 = new GateDTO();
        gateDTO1.setId(1L);
        GateDTO gateDTO2 = new GateDTO();
        assertThat(gateDTO1).isNotEqualTo(gateDTO2);
        gateDTO2.setId(gateDTO1.getId());
        assertThat(gateDTO1).isEqualTo(gateDTO2);
        gateDTO2.setId(2L);
        assertThat(gateDTO1).isNotEqualTo(gateDTO2);
        gateDTO1.setId(null);
        assertThat(gateDTO1).isNotEqualTo(gateDTO2);
    }
}
