package com.dirijable.userservice.controller;

import com.dirijable.userservice.dto.filter.NameFilter;
import com.dirijable.userservice.dto.pagination.PageResponse;
import com.dirijable.userservice.dto.user.UserCreateDto;
import com.dirijable.userservice.dto.user.UserResponseDto;
import com.dirijable.userservice.dto.user.UserUpdateDto;
import com.dirijable.userservice.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<UserResponseDto> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponse<UserResponseDto>> findAll(@Valid NameFilter filter,
                                                                 Pageable pageable) {
        return ResponseEntity.ok(userService.findAll(filter, pageable));
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> saveUser(@RequestBody @Valid UserCreateDto createDto) {
        UserResponseDto response = userService.create(createDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id:\\d+}")
    public ResponseEntity<UserResponseDto> updateById(@RequestBody @Valid UserUpdateDto updateDto,
                                                      @PathVariable("id") Long id) {
        return ResponseEntity.ok(userService.update(id, updateDto));
    }

    @PatchMapping("/{id:\\d+}/status")
    public ResponseEntity<Void> changeStatus(@PathVariable("id") Long id,
                                             @RequestParam("active") boolean active) {
        userService.changeStatus(id, active);
        return ResponseEntity.ok().build();
    }
}