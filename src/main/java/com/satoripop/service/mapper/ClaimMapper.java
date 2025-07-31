package com.satoripop.service.mapper;

import com.satoripop.domain.Administrator;
import com.satoripop.domain.Agent;
import com.satoripop.domain.Claim;
import com.satoripop.domain.ClaimTemplate;
import com.satoripop.domain.Customer;
import com.satoripop.domain.ModelAI;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.dto.AgentDTO;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.dto.ClaimTemplateDTO;
import com.satoripop.service.dto.CustomerDTO;
import com.satoripop.service.dto.ModelAIDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Claim} and its DTO {@link ClaimDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClaimMapper extends EntityMapper<ClaimDTO, Claim> {
    @Mapping(target = "claimTemplate", source = "claimTemplate", qualifiedByName = "claimTemplateId")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "customerId")
    @Mapping(target = "agent", source = "agent", qualifiedByName = "agentId")
    @Mapping(target = "administrator", source = "administrator", qualifiedByName = "administratorId")
    @Mapping(target = "modelAI", source = "modelAI", qualifiedByName = "modelAIId")
    ClaimDTO toDto(Claim s);

    @Named("claimTemplateId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimTemplateDTO toDtoClaimTemplateId(ClaimTemplate claimTemplate);

    @Named("customerId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CustomerDTO toDtoCustomerId(Customer customer);

    @Named("agentId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AgentDTO toDtoAgentId(Agent agent);

    @Named("administratorId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AdministratorDTO toDtoAdministratorId(Administrator administrator);

    @Named("modelAIId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ModelAIDTO toDtoModelAIId(ModelAI modelAI);
}
