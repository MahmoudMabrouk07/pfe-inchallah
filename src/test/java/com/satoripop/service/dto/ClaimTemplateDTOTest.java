package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClaimTemplateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimTemplateDTO.class);
        ClaimTemplateDTO claimTemplateDTO1 = new ClaimTemplateDTO();
        claimTemplateDTO1.setId(1L);
        ClaimTemplateDTO claimTemplateDTO2 = new ClaimTemplateDTO();
        assertThat(claimTemplateDTO1).isNotEqualTo(claimTemplateDTO2);
        claimTemplateDTO2.setId(claimTemplateDTO1.getId());
        assertThat(claimTemplateDTO1).isEqualTo(claimTemplateDTO2);
        claimTemplateDTO2.setId(2L);
        assertThat(claimTemplateDTO1).isNotEqualTo(claimTemplateDTO2);
        claimTemplateDTO1.setId(null);
        assertThat(claimTemplateDTO1).isNotEqualTo(claimTemplateDTO2);
    }
}
