package com.dirijable.userservice.service.card;

import com.dirijable.userservice.db.entity.Card;
import com.dirijable.userservice.db.entity.User;
import com.dirijable.userservice.db.repository.CardRepository;
import com.dirijable.userservice.db.repository.UserRepository;
import com.dirijable.userservice.dto.card.CardCreateDto;
import com.dirijable.userservice.dto.card.CardResponseDto;
import com.dirijable.userservice.dto.card.CardUpdateDto;
import com.dirijable.userservice.dto.filter.NameFilter;
import com.dirijable.userservice.dto.pagination.PageResponse;
import com.dirijable.userservice.exception.business.conflict.CardLimitExceededException;
import com.dirijable.userservice.exception.business.notfound.CardNotFoundException;
import com.dirijable.userservice.mapper.CardMapper;
import com.dirijable.userservice.specification.CardSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;
    private final CardMapper cardMapper;

    @Override
    @Transactional
    public CardResponseDto create(Long userId, CardCreateDto dto) {
        if (userRepository.countCardsByUserid(userId) >= 5) {
            throw new CardLimitExceededException("User already has 5 cards");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CardNotFoundException("User not found"));
        Card card = cardMapper.toEntity(dto);
        user.addCard(card);

        return cardMapper.toResponse(cardRepository.save(card));
    }

    @Override
    public CardResponseDto findById(Long id) {
        return cardRepository.findById(id)
                .map(cardMapper::toResponse)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));
    }

    @Override
    public PageResponse<CardResponseDto> findAll(NameFilter filter, Pageable pageable) {
        Specification<Card> spec = CardSpec.filterBy(filter);
        return PageResponse.of(
                cardRepository.findAll(spec, pageable)
                        .map(cardMapper::toResponse)
        );
    }

    @Override
    public List<CardResponseDto> findAllByUserId(Long userId) {
        return cardRepository.findAllByUserId(userId)
                .stream()
                .map(cardMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CardResponseDto update(Long id, CardUpdateDto dto) {
        return cardRepository.findById(id)
                .map(card -> cardMapper.updateEntity(dto, card))
                .map(cardMapper::toResponse)
                .orElseThrow(() -> new CardNotFoundException("Card not found"));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!cardRepository.existsById(id)) {
            throw new CardNotFoundException("Card not found");
        }
        cardRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void changeStatus(Long id, boolean active) {
        if (!cardRepository.existsById(id)) {
            throw new CardNotFoundException("Card not found");
        }
        cardRepository.updateStatusById(id, active);
    }
}