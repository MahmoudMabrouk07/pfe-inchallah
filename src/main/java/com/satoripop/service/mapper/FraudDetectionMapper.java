package com.satoripop.service.mapper;

import com.satoripop.domain.FraudDetection;
import com.satoripop.domain.ModelAI;
import com.satoripop.service.dto.FraudDetectionDTO;
import com.satoripop.service.dto.ModelAIDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FraudDetection} and its DTO {@link FraudDetectionDTO}.
 */
@Mapper(componentModel = "spring")
public interface FraudDetectionMapper extends EntityMapper<FraudDetectionDTO, FraudDetection> {
    @Mapping(target = "modelAI", source = "modelAI", qualifiedByName = "modelAIId")
    FraudDetectionDTO toDto(FraudDetection s);

    @Named("modelAIId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ModelAIDTO toDtoModelAIId(ModelAI modelAI);
}
