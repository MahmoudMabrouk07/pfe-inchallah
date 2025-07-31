package com.satoripop.service.mapper;

import com.satoripop.domain.Gate;
import com.satoripop.domain.WorkflowInstance;
import com.satoripop.service.dto.GateDTO;
import com.satoripop.service.dto.WorkflowInstanceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Gate} and its DTO {@link GateDTO}.
 */
@Mapper(componentModel = "spring")
public interface GateMapper extends EntityMapper<GateDTO, Gate> {
    @Mapping(target = "workflowInstance", source = "workflowInstance", qualifiedByName = "workflowInstanceId")
    GateDTO toDto(Gate s);

    @Named("workflowInstanceId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkflowInstanceDTO toDtoWorkflowInstanceId(WorkflowInstance workflowInstance);
}
