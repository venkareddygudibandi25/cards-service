package com.bank.cardsservice.service.impl;

import com.bank.cardsservice.dto.CardDto;
import com.bank.cardsservice.entity.Card;
import com.bank.cardsservice.exception.CardAlreadyExistsException;
import com.bank.cardsservice.exception.ResourceNotFoundException;
import com.bank.cardsservice.repository.CardRepository;
import com.bank.cardsservice.service.ICardsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardsServiceImpl implements ICardsService {

    private final CardRepository cardRepository;

    @Override
    public void createCard(CardDto cardDto) {
        Optional<Card> optionalCard = cardRepository.findByCustomerId(cardDto.getCustomerId());
        if (optionalCard.isPresent()) {
            throw new CardAlreadyExistsException("Card already registered with given customerId " + cardDto.getCustomerId());
        }
        Optional<Card> optionalCardByNumber = cardRepository.findByCardNumber(cardDto.getCardNumber());
        if (optionalCardByNumber.isPresent()) {
            throw new CardAlreadyExistsException("Card already registered with given cardNumber " + cardDto.getCardNumber());
        }
        Card card = mapToCard(cardDto, new Card());
        cardRepository.save(card);
    }

    @Override
    public CardDto fetchCard(Long customerId) {
        Card card = cardRepository.findByCustomerId(customerId).orElseThrow(
                () -> new ResourceNotFoundException("Card", "customerId", customerId.toString())
        );
        return mapToCardDto(card, new CardDto());
    }

    @Override
    public boolean updateCard(CardDto cardDto) {
        boolean isUpdated = false;
        if (cardDto.getCardNumber() != null) {
            Card card = cardRepository.findByCardNumber(cardDto.getCardNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Card", "CardNumber", cardDto.getCardNumber())
            );
            mapToCard(cardDto, card);
            cardRepository.save(card);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    @Transactional
    public boolean deleteCard(Long customerId) {
        Card card = cardRepository.findByCustomerId(customerId).orElseThrow(
                () -> new ResourceNotFoundException("Card", "customerId", customerId.toString())
        );
        cardRepository.deleteByCustomerId(card.getCustomerId());
        return true;
    }

    private Card mapToCard(CardDto cardDto, Card card) {
        card.setCustomerId(cardDto.getCustomerId());
        card.setCardNumber(cardDto.getCardNumber());
        card.setCardType(cardDto.getCardType());
        card.setTotalLimit(cardDto.getTotalLimit());
        card.setAmountUsed(cardDto.getAmountUsed());
        card.setAvailableAmount(cardDto.getAvailableAmount());
        return card;
    }

    private CardDto mapToCardDto(Card card, CardDto cardDto) {
        cardDto.setCustomerId(card.getCustomerId());
        cardDto.setCardNumber(card.getCardNumber());
        cardDto.setCardType(card.getCardType());
        cardDto.setTotalLimit(card.getTotalLimit());
        cardDto.setAmountUsed(card.getAmountUsed());
        cardDto.setAvailableAmount(card.getAvailableAmount());
        return cardDto;
    }
}
