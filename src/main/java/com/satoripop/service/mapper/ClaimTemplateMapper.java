package com.satoripop.service.mapper;

import com.satoripop.domain.ClaimTemplate;
import com.satoripop.service.dto.ClaimTemplateDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ClaimTemplate} and its DTO {@link ClaimTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClaimTemplateMapper extends EntityMapper<ClaimTemplateDTO, ClaimTemplate> {}
