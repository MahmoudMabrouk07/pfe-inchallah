package com.satoripop.domain;

import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.GateTestSamples.*;
import static com.satoripop.domain.TaskTestSamples.*;
import static com.satoripop.domain.WorkflowInstanceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class WorkflowInstanceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkflowInstance.class);
        WorkflowInstance workflowInstance1 = getWorkflowInstanceSample1();
        WorkflowInstance workflowInstance2 = new WorkflowInstance();
        assertThat(workflowInstance1).isNotEqualTo(workflowInstance2);

        workflowInstance2.setId(workflowInstance1.getId());
        assertThat(workflowInstance1).isEqualTo(workflowInstance2);

        workflowInstance2 = getWorkflowInstanceSample2();
        assertThat(workflowInstance1).isNotEqualTo(workflowInstance2);
    }

    @Test
    void taskTest() {
        WorkflowInstance workflowInstance = getWorkflowInstanceRandomSampleGenerator();
        Task taskBack = getTaskRandomSampleGenerator();

        workflowInstance.addTask(taskBack);
        assertThat(workflowInstance.getTasks()).containsOnly(taskBack);
        assertThat(taskBack.getWorkflowInstance()).isEqualTo(workflowInstance);

        workflowInstance.removeTask(taskBack);
        assertThat(workflowInstance.getTasks()).doesNotContain(taskBack);
        assertThat(taskBack.getWorkflowInstance()).isNull();

        workflowInstance.tasks(new HashSet<>(Set.of(taskBack)));
        assertThat(workflowInstance.getTasks()).containsOnly(taskBack);
        assertThat(taskBack.getWorkflowInstance()).isEqualTo(workflowInstance);

        workflowInstance.setTasks(new HashSet<>());
        assertThat(workflowInstance.getTasks()).doesNotContain(taskBack);
        assertThat(taskBack.getWorkflowInstance()).isNull();
    }

    @Test
    void gateTest() {
        WorkflowInstance workflowInstance = getWorkflowInstanceRandomSampleGenerator();
        Gate gateBack = getGateRandomSampleGenerator();

        workflowInstance.addGate(gateBack);
        assertThat(workflowInstance.getGates()).containsOnly(gateBack);
        assertThat(gateBack.getWorkflowInstance()).isEqualTo(workflowInstance);

        workflowInstance.removeGate(gateBack);
        assertThat(workflowInstance.getGates()).doesNotContain(gateBack);
        assertThat(gateBack.getWorkflowInstance()).isNull();

        workflowInstance.gates(new HashSet<>(Set.of(gateBack)));
        assertThat(workflowInstance.getGates()).containsOnly(gateBack);
        assertThat(gateBack.getWorkflowInstance()).isEqualTo(workflowInstance);

        workflowInstance.setGates(new HashSet<>());
        assertThat(workflowInstance.getGates()).doesNotContain(gateBack);
        assertThat(gateBack.getWorkflowInstance()).isNull();
    }

    @Test
    void claimTest() {
        WorkflowInstance workflowInstance = getWorkflowInstanceRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        workflowInstance.setClaim(claimBack);
        assertThat(workflowInstance.getClaim()).isEqualTo(claimBack);

        workflowInstance.claim(null);
        assertThat(workflowInstance.getClaim()).isNull();
    }
}
