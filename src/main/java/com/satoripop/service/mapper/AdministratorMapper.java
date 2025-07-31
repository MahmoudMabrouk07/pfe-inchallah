package com.satoripop.service.mapper;

import com.satoripop.domain.Administrator;
import com.satoripop.domain.Organization;
import com.satoripop.domain.User;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.dto.OrganizationDTO;
import com.satoripop.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Administrator} and its DTO {@link AdministratorDTO}.
 */
@Mapper(componentModel = "spring")
public interface AdministratorMapper extends EntityMapper<AdministratorDTO, Administrator> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationId")
    AdministratorDTO toDto(Administrator s);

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
