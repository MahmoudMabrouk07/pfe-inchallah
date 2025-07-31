package com.satoripop.domain;

import static com.satoripop.domain.TaskTestSamples.*;
import static com.satoripop.domain.WorkflowInstanceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Task.class);
        Task task1 = getTaskSample1();
        Task task2 = new Task();
        assertThat(task1).isNotEqualTo(task2);

        task2.setId(task1.getId());
        assertThat(task1).isEqualTo(task2);

        task2 = getTaskSample2();
        assertThat(task1).isNotEqualTo(task2);
    }

    @Test
    void workflowInstanceTest() {
        Task task = getTaskRandomSampleGenerator();
        WorkflowInstance workflowInstanceBack = getWorkflowInstanceRandomSampleGenerator();

        task.setWorkflowInstance(workflowInstanceBack);
        assertThat(task.getWorkflowInstance()).isEqualTo(workflowInstanceBack);

        task.workflowInstance(null);
        assertThat(task.getWorkflowInstance()).isNull();
    }
}
