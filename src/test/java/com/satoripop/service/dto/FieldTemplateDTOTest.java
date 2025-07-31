package com.satoripop.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTemplateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTemplateDTO.class);
        FieldTemplateDTO fieldTemplateDTO1 = new FieldTemplateDTO();
        fieldTemplateDTO1.setId(1L);
        FieldTemplateDTO fieldTemplateDTO2 = new FieldTemplateDTO();
        assertThat(fieldTemplateDTO1).isNotEqualTo(fieldTemplateDTO2);
        fieldTemplateDTO2.setId(fieldTemplateDTO1.getId());
        assertThat(fieldTemplateDTO1).isEqualTo(fieldTemplateDTO2);
        fieldTemplateDTO2.setId(2L);
        assertThat(fieldTemplateDTO1).isNotEqualTo(fieldTemplateDTO2);
        fieldTemplateDTO1.setId(null);
        assertThat(fieldTemplateDTO1).isNotEqualTo(fieldTemplateDTO2);
    }
}
