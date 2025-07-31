package com.satoripop.service.mapper;

import com.satoripop.domain.Claim;
import com.satoripop.domain.WorkflowInstance;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.dto.WorkflowInstanceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkflowInstance} and its DTO {@link WorkflowInstanceDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkflowInstanceMapper extends EntityMapper<WorkflowInstanceDTO, WorkflowInstance> {
    @Mapping(target = "claim", source = "claim", qualifiedByName = "claimId")
    WorkflowInstanceDTO toDto(WorkflowInstance s);

    @Named("claimId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimDTO toDtoClaimId(Claim claim);
}
