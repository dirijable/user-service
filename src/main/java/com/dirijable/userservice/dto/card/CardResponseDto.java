package com.dirijable.userservice.dto.card;

import java.time.LocalDate;

public record CardResponseDto(
        Long id,
        String number,
        String holder,
        LocalDate expirationDate,
        boolean active
) {}