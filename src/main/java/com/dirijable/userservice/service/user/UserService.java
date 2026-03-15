package com.dirijable.userservice.service.user;

import com.dirijable.userservice.dto.filter.NameFilter;
import com.dirijable.userservice.dto.pagination.PageResponse;
import com.dirijable.userservice.dto.user.UserCreateDto;
import com.dirijable.userservice.dto.user.UserResponseDto;
import com.dirijable.userservice.dto.user.UserUpdateDto;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponseDto create(UserCreateDto dto);

    UserResponseDto findById(Long id);

    PageResponse<UserResponseDto> findAll(NameFilter filter, Pageable pageable);

    UserResponseDto update(Long id, UserUpdateDto dto);

    void delete(Long id);

    void changeStatus(Long id, boolean active);
}