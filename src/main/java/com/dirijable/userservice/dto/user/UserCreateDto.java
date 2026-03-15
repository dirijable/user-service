package com.dirijable.userservice.dto.user;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UserCreateDto(

        @NotBlank @Size(min = 1, max = 128)
        String name,

        @NotBlank @Size(min = 1, max = 128)
        String surname,

        @NotNull @PastOrPresent
        LocalDate birthDate,

        @Email @NotBlank @Size(min = 1, max = 64)
        String email
) {
}
