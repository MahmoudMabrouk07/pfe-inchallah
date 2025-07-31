package com.satoripop.domain;

import static com.satoripop.domain.FraudDetectionTestSamples.*;
import static com.satoripop.domain.ModelAITestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FraudDetectionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FraudDetection.class);
        FraudDetection fraudDetection1 = getFraudDetectionSample1();
        FraudDetection fraudDetection2 = new FraudDetection();
        assertThat(fraudDetection1).isNotEqualTo(fraudDetection2);

        fraudDetection2.setId(fraudDetection1.getId());
        assertThat(fraudDetection1).isEqualTo(fraudDetection2);

        fraudDetection2 = getFraudDetectionSample2();
        assertThat(fraudDetection1).isNotEqualTo(fraudDetection2);
    }

    @Test
    void modelAITest() {
        FraudDetection fraudDetection = getFraudDetectionRandomSampleGenerator();
        ModelAI modelAIBack = getModelAIRandomSampleGenerator();

        fraudDetection.setModelAI(modelAIBack);
        assertThat(fraudDetection.getModelAI()).isEqualTo(modelAIBack);

        fraudDetection.modelAI(null);
        assertThat(fraudDetection.getModelAI()).isNull();
    }
}
