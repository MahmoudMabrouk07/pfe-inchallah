package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ModelAIDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ModelAIDTO.class);
        ModelAIDTO modelAIDTO1 = new ModelAIDTO();
        modelAIDTO1.setId(1L);
        ModelAIDTO modelAIDTO2 = new ModelAIDTO();
        assertThat(modelAIDTO1).isNotEqualTo(modelAIDTO2);
        modelAIDTO2.setId(modelAIDTO1.getId());
        assertThat(modelAIDTO1).isEqualTo(modelAIDTO2);
        modelAIDTO2.setId(2L);
        assertThat(modelAIDTO1).isNotEqualTo(modelAIDTO2);
        modelAIDTO1.setId(null);
        assertThat(modelAIDTO1).isNotEqualTo(modelAIDTO2);
    }
}
