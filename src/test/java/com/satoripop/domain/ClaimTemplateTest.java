package com.satoripop.domain;

import static com.satoripop.domain.ClaimTemplateTestSamples.*;
import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.FieldTemplateTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClaimTemplateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClaimTemplate.class);
        ClaimTemplate claimTemplate1 = getClaimTemplateSample1();
        ClaimTemplate claimTemplate2 = new ClaimTemplate();
        assertThat(claimTemplate1).isNotEqualTo(claimTemplate2);

        claimTemplate2.setId(claimTemplate1.getId());
        assertThat(claimTemplate1).isEqualTo(claimTemplate2);

        claimTemplate2 = getClaimTemplateSample2();
        assertThat(claimTemplate1).isNotEqualTo(claimTemplate2);
    }

    @Test
    void fieldTemplateTest() {
        ClaimTemplate claimTemplate = getClaimTemplateRandomSampleGenerator();
        FieldTemplate fieldTemplateBack = getFieldTemplateRandomSampleGenerator();

        claimTemplate.addFieldTemplate(fieldTemplateBack);
        assertThat(claimTemplate.getFieldTemplates()).containsOnly(fieldTemplateBack);
        assertThat(fieldTemplateBack.getClaimTemplate()).isEqualTo(claimTemplate);

        claimTemplate.removeFieldTemplate(fieldTemplateBack);
        assertThat(claimTemplate.getFieldTemplates()).doesNotContain(fieldTemplateBack);
        assertThat(fieldTemplateBack.getClaimTemplate()).isNull();

        claimTemplate.fieldTemplates(new HashSet<>(Set.of(fieldTemplateBack)));
        assertThat(claimTemplate.getFieldTemplates()).containsOnly(fieldTemplateBack);
        assertThat(fieldTemplateBack.getClaimTemplate()).isEqualTo(claimTemplate);

        claimTemplate.setFieldTemplates(new HashSet<>());
        assertThat(claimTemplate.getFieldTemplates()).doesNotContain(fieldTemplateBack);
        assertThat(fieldTemplateBack.getClaimTemplate()).isNull();
    }

    @Test
    void claimTest() {
        ClaimTemplate claimTemplate = getClaimTemplateRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        claimTemplate.setClaim(claimBack);
        assertThat(claimTemplate.getClaim()).isEqualTo(claimBack);
        assertThat(claimBack.getClaimTemplate()).isEqualTo(claimTemplate);

        claimTemplate.claim(null);
        assertThat(claimTemplate.getClaim()).isNull();
        assertThat(claimBack.getClaimTemplate()).isNull();
    }
}
