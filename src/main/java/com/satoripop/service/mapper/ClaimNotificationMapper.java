package com.satoripop.service.mapper;

import com.satoripop.domain.Administrator;
import com.satoripop.domain.Agent;
import com.satoripop.domain.Claim;
import com.satoripop.domain.ClaimNotification;
import com.satoripop.domain.Customer;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.dto.AgentDTO;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.dto.ClaimNotificationDTO;
import com.satoripop.service.dto.CustomerDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ClaimNotification} and its DTO {@link ClaimNotificationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClaimNotificationMapper extends EntityMapper<ClaimNotificationDTO, ClaimNotification> {
    @Mapping(target = "claim", source = "claim", qualifiedByName = "claimId")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "customerId")
    @Mapping(target = "agent", source = "agent", qualifiedByName = "agentId")
    @Mapping(target = "administrator", source = "administrator", qualifiedByName = "administratorId")
    ClaimNotificationDTO toDto(ClaimNotification s);

    @Named("claimId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimDTO toDtoClaimId(Claim claim);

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
}
