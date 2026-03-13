package com.dirijable.userservice.mapper;

import com.dirijable.userservice.db.entity.Card;
import com.dirijable.userservice.dto.card.CardCreateDto;
import com.dirijable.userservice.dto.card.CardResponseDto;
import com.dirijable.userservice.dto.card.CardUpdateDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CardMapper {

    @Mapping(target = "active", constant = "true")
    Card toEntity(CardCreateDto createDto);

    CardResponseDto toResponse(Card card);

    Card updateEntity(CardUpdateDto updateDto, @MappingTarget Card card);
}