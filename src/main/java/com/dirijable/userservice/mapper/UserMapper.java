package com.dirijable.userservice.mapper;

import com.dirijable.userservice.db.entity.User;
import com.dirijable.userservice.dto.user.UserCreateDto;
import com.dirijable.userservice.dto.user.UserResponseDto;
import com.dirijable.userservice.dto.user.UserUpdateDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    @Mapping(target = "active", constant = "true")
    User toEntity(UserCreateDto createDto);

    UserResponseDto toResponse(User user);

    User updateEntity(UserUpdateDto updateDto, @MappingTarget User user);
}
