package com.satoripop.service.mapper;

import com.satoripop.domain.ModelAI;
import com.satoripop.service.dto.ModelAIDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ModelAI} and its DTO {@link ModelAIDTO}.
 */
@Mapper(componentModel = "spring")
public interface ModelAIMapper extends EntityMapper<ModelAIDTO, ModelAI> {}
