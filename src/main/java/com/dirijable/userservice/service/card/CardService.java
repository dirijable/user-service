package com.dirijable.userservice.service.card;

import com.dirijable.userservice.dto.card.CardCreateDto;
import com.dirijable.userservice.dto.card.CardResponseDto;
import com.dirijable.userservice.dto.card.CardUpdateDto;
import com.dirijable.userservice.dto.filter.NameFilter;
import com.dirijable.userservice.dto.pagination.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CardService {

    CardResponseDto create(Long userId, CardCreateDto dto);

    CardResponseDto findById(Long id);

    PageResponse<CardResponseDto> findAll(NameFilter filter, Pageable pageable);

    List<CardResponseDto> findAllByUserId(Long userId);

    CardResponseDto update(Long id, CardUpdateDto dto);

    void delete(Long id);

    void changeStatus(Long id, boolean active);
}