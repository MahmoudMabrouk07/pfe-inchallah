package com.satoripop.service.mapper;

import com.satoripop.domain.Claim;
import com.satoripop.domain.Document;
import com.satoripop.service.dto.ClaimDTO;
import com.satoripop.service.dto.DocumentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Document} and its DTO {@link DocumentDTO}.
 */
@Mapper(componentModel = "spring")
public interface DocumentMapper extends EntityMapper<DocumentDTO, Document> {
    @Mapping(target = "claim", source = "claim", qualifiedByName = "claimId")
    DocumentDTO toDto(Document s);

    @Named("claimId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClaimDTO toDtoClaimId(Claim claim);
}
