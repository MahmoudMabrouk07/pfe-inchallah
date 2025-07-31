package com.satoripop.domain;

import static com.satoripop.domain.GateTestSamples.*;
import static com.satoripop.domain.WorkflowInstanceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Gate.class);
        Gate gate1 = getGateSample1();
        Gate gate2 = new Gate();
        assertThat(gate1).isNotEqualTo(gate2);

        gate2.setId(gate1.getId());
        assertThat(gate1).isEqualTo(gate2);

        gate2 = getGateSample2();
        assertThat(gate1).isNotEqualTo(gate2);
    }

    @Test
    void workflowInstanceTest() {
        Gate gate = getGateRandomSampleGenerator();
        WorkflowInstance workflowInstanceBack = getWorkflowInstanceRandomSampleGenerator();

        gate.setWorkflowInstance(workflowInstanceBack);
        assertThat(gate.getWorkflowInstance()).isEqualTo(workflowInstanceBack);

        gate.workflowInstance(null);
        assertThat(gate.getWorkflowInstance()).isNull();
    }
}
