package com.satoripop.service.mapper;

import com.satoripop.domain.ClaimHistory;
import com.satoripop.service.dto.ClaimHistoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ClaimHistory} and its DTO {@link ClaimHistoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClaimHistoryMapper extends EntityMapper<ClaimHistoryDTO, ClaimHistory> {}
