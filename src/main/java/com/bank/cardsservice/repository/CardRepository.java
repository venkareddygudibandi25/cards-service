package com.bank.cardsservice.repository;

import com.bank.cardsservice.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByCustomerId(Long customerId);
    Optional<Card> findByCardNumber(String cardNumber);
    void deleteByCustomerId(Long customerId);
}
