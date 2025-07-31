package com.satoripop.service.mapper;

import com.satoripop.domain.Agent;
import com.satoripop.domain.Organization;
import com.satoripop.domain.User;
import com.satoripop.service.dto.AgentDTO;
import com.satoripop.service.dto.OrganizationDTO;
import com.satoripop.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Agent} and its DTO {@link AgentDTO}.
 */
@Mapper(componentModel = "spring")
public interface AgentMapper extends EntityMapper<AgentDTO, Agent> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationId")
    AgentDTO toDto(Agent s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("organizationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrganizationDTO toDtoOrganizationId(Organization organization);
}
