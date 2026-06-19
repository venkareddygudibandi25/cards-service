package com.bank.cardsservice.service;

import com.bank.cardsservice.dto.CardDto;

public interface ICardsService {

    /**
     * @param cardDto - CardDto Object
     */
    void createCard(CardDto cardDto);

    /**
     * @param customerId - Long Input
     * @return Card Details based on customerId
     */
    CardDto fetchCard(Long customerId);

    /**
     * @param cardDto - CardDto Object
     * @return boolean indicating if the update of Card details is successful or not
     */
    boolean updateCard(CardDto cardDto);

    /**
     * @param customerId - Long Input
     * @return boolean indicating if the delete of Card details is successful or not
     */
    boolean deleteCard(Long customerId);
}
