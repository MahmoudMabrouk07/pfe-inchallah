package com.satoripop.service.mapper;

import com.satoripop.domain.Organization;
import com.satoripop.service.dto.OrganizationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Organization} and its DTO {@link OrganizationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrganizationMapper extends EntityMapper<OrganizationDTO, Organization> {
    OrganizationDTO toDto(Organization organization);

    Organization toEntity(OrganizationDTO organizationDTO);
}
