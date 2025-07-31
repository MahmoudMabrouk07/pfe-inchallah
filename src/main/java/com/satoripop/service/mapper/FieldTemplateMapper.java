package com.satoripop.service.mapper;

import com.satoripop.domain.ClaimTemplate;
import com.satoripop.domain.FieldTemplate;
import com.satoripop.service.dto.ClaimTemplateDTO;
import com.satoripop.service.dto.FieldTemplateDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FieldTemplate} and its DTO {@link FieldTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface FieldTemplateMapper extends EntityMapper<FieldTemplateDTO, FieldTemplate> {
    @Mapping(target = "claimTemplate", source = "claimTemplate", qualifiedByName = "claimTemplateId")
    FieldTemplateDTO toDto(FieldTemplate s);

    @Named("claimTemplateId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimTemplateDTO toDtoClaimTemplateId(ClaimTemplate claimTemplate);
}
