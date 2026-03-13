package com.dirijable.userservice.dto.user;

import java.time.LocalDate;

public record UserResponseDto(
        Long id,
        String name,
        String surname,
        String email,
        LocalDate birthDate,
        boolean active
) {
}
