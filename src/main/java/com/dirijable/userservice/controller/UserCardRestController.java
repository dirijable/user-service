package com.dirijable.userservice.controller;


import com.dirijable.userservice.dto.card.CardCreateDto;
import com.dirijable.userservice.dto.card.CardResponseDto;
import com.dirijable.userservice.service.card.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users/{userId:\\d+}/cards")
@RequiredArgsConstructor
public class UserCardRestController {

    private final CardService cardService;

    @PostMapping
    public ResponseEntity<CardResponseDto> createCard(@PathVariable("userId") Long userId,
                                                      @RequestBody @Valid CardCreateDto createDto) {
        CardResponseDto response = cardService.create(userId, createDto);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CardResponseDto>> findAllByUserId(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(cardService.findAllByUserId(userId));
    }
}