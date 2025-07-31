package com.satoripop.domain;

import static com.satoripop.domain.ClaimTemplateTestSamples.*;
import static com.satoripop.domain.FieldTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTemplate.class);
        FieldTemplate fieldTemplate1 = getFieldTemplateSample1();
        FieldTemplate fieldTemplate2 = new FieldTemplate();
        assertThat(fieldTemplate1).isNotEqualTo(fieldTemplate2);

        fieldTemplate2.setId(fieldTemplate1.getId());
        assertThat(fieldTemplate1).isEqualTo(fieldTemplate2);

        fieldTemplate2 = getFieldTemplateSample2();
        assertThat(fieldTemplate1).isNotEqualTo(fieldTemplate2);
    }

    @Test
    void claimTemplateTest() {
        FieldTemplate fieldTemplate = getFieldTemplateRandomSampleGenerator();
        ClaimTemplate claimTemplateBack = getClaimTemplateRandomSampleGenerator();

        fieldTemplate.setClaimTemplate(claimTemplateBack);
        assertThat(fieldTemplate.getClaimTemplate()).isEqualTo(claimTemplateBack);

        fieldTemplate.claimTemplate(null);
        assertThat(fieldTemplate.getClaimTemplate()).isNull();
    }
}
