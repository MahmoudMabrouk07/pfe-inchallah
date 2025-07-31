package com.satoripop.service.mapper;

import com.satoripop.domain.Task;
import com.satoripop.domain.WorkflowInstance;
import com.satoripop.service.dto.TaskDTO;
import com.satoripop.service.dto.WorkflowInstanceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Task} and its DTO {@link TaskDTO}.
 */
@Mapper(componentModel = "spring")
public interface TaskMapper extends EntityMapper<TaskDTO, Task> {
    @Mapping(target = "workflowInstance", source = "workflowInstance", qualifiedByName = "workflowInstanceId")
    TaskDTO toDto(Task s);

    @Named("workflowInstanceId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkflowInstanceDTO toDtoWorkflowInstanceId(WorkflowInstance workflowInstance);
}
