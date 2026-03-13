package com.dirijable.userservice.service.user;

import com.dirijable.userservice.db.entity.User;
import com.dirijable.userservice.db.repository.UserRepository;
import com.dirijable.userservice.dto.filter.NameFilter;
import com.dirijable.userservice.dto.pagination.PageResponse;
import com.dirijable.userservice.dto.user.UserCreateDto;
import com.dirijable.userservice.dto.user.UserResponseDto;
import com.dirijable.userservice.dto.user.UserUpdateDto;
import com.dirijable.userservice.exception.business.conflict.EmailAlreadyExistException;
import com.dirijable.userservice.exception.business.notfound.UserNotFoundException;
import com.dirijable.userservice.mapper.UserMapper;
import com.dirijable.userservice.specification.UserSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponseDto create(UserCreateDto dto) {
        if(userRepository.existsByEmail(dto.email()))
            throw new EmailAlreadyExistException("Email '%s' already exist".formatted(dto.email()));
        User user = userMapper.toEntity(dto);
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponseDto findById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    public PageResponse<UserResponseDto> findAll(NameFilter filter, Pageable pageable) {
        Specification<User> spec = UserSpec.filterBy(filter);
        return PageResponse.of(
                userRepository
                        .findAll(spec, pageable)
                        .map(userMapper::toResponse)
        );
    }

    @Override
    @Transactional
    public UserResponseDto update(Long id, UserUpdateDto dto) {
        return userRepository.findById(id)
                .map(user -> userMapper.updateEntity(dto, user))
                .map(userMapper::toResponse)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void changeStatus(Long id, boolean active) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
        userRepository.updateStatusById(id, active);
    }
}