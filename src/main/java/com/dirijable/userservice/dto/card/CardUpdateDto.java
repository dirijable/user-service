package com.dirijable.userservice.dto.card;

import java.time.LocalDate;

public record CardUpdateDto(
        String holder,
        LocalDate expirationDate
) {
}