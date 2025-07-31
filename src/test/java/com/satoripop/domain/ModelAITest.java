package com.satoripop.domain;

import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.FraudDetectionTestSamples.*;
import static com.satoripop.domain.ModelAITestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ModelAITest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ModelAI.class);
        ModelAI modelAI1 = getModelAISample1();
        ModelAI modelAI2 = new ModelAI();
        assertThat(modelAI1).isNotEqualTo(modelAI2);

        modelAI2.setId(modelAI1.getId());
        assertThat(modelAI1).isEqualTo(modelAI2);

        modelAI2 = getModelAISample2();
        assertThat(modelAI1).isNotEqualTo(modelAI2);
    }

    @Test
    void fraudDetectionTest() {
        ModelAI modelAI = getModelAIRandomSampleGenerator();
        FraudDetection fraudDetectionBack = getFraudDetectionRandomSampleGenerator();

        modelAI.addFraudDetection(fraudDetectionBack);
        assertThat(modelAI.getFraudDetections()).containsOnly(fraudDetectionBack);
        assertThat(fraudDetectionBack.getModelAI()).isEqualTo(modelAI);

        modelAI.removeFraudDetection(fraudDetectionBack);
        assertThat(modelAI.getFraudDetections()).doesNotContain(fraudDetectionBack);
        assertThat(fraudDetectionBack.getModelAI()).isNull();

        modelAI.fraudDetections(new HashSet<>(Set.of(fraudDetectionBack)));
        assertThat(modelAI.getFraudDetections()).containsOnly(fraudDetectionBack);
        assertThat(fraudDetectionBack.getModelAI()).isEqualTo(modelAI);

        modelAI.setFraudDetections(new HashSet<>());
        assertThat(modelAI.getFraudDetections()).doesNotContain(fraudDetectionBack);
        assertThat(fraudDetectionBack.getModelAI()).isNull();
    }

    @Test
    void claimTest() {
        ModelAI modelAI = getModelAIRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        modelAI.addClaim(claimBack);
        assertThat(modelAI.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getModelAI()).isEqualTo(modelAI);

        modelAI.removeClaim(claimBack);
        assertThat(modelAI.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getModelAI()).isNull();

        modelAI.claims(new HashSet<>(Set.of(claimBack)));
        assertThat(modelAI.getClaims()).containsOnly(claimBack);
        assertThat(claimBack.getModelAI()).isEqualTo(modelAI);

        modelAI.setClaims(new HashSet<>());
        assertThat(modelAI.getClaims()).doesNotContain(claimBack);
        assertThat(claimBack.getModelAI()).isNull();
    }
}
