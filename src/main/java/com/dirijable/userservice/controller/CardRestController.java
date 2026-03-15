package com.dirijable.userservice.controller;

import com.dirijable.userservice.dto.card.CardResponseDto;
import com.dirijable.userservice.service.card.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardRestController {

    private final CardService cardService;

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<CardResponseDto> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(cardService.findById(id));
    }

    @PatchMapping("/{id:\\d+}/status")
    public ResponseEntity<Void> changeStatus(@PathVariable("id") Long id,
                                             @RequestParam("active") boolean active) {
        cardService.changeStatus(id, active);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        cardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}