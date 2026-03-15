package com.dirijable.userservice.dto.user;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UserUpdateDto(

        @Size(min = 1, max = 128)
        String name,

        @Size(min = 1, max = 128)
        String surname,

        @PastOrPresent
        LocalDate birthDate,

        @Email @Size(min = 1, max = 64)
        String email
) {
}
