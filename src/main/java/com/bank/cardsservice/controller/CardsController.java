package com.bank.cardsservice.controller;

import com.bank.cardsservice.dto.CardDto;
import com.bank.cardsservice.dto.ResponseDto;
import com.bank.cardsservice.service.ICardsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Validated
public class CardsController {

    private final ICardsService iCardsService;

    @PostMapping
    public ResponseEntity<ResponseDto> createCard(@Valid @RequestBody CardDto cardDto) {
        iCardsService.createCard(cardDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "Card created successfully"));
    }

    @GetMapping
    public ResponseEntity<CardDto> fetchCardDetails(@RequestParam Long customerId) {
        CardDto cardDto = iCardsService.fetchCard(customerId);
        return ResponseEntity.status(HttpStatus.OK).body(cardDto);
    }

    @PutMapping
    public ResponseEntity<ResponseDto> updateCardDetails(@Valid @RequestBody CardDto cardDto) {
        boolean isUpdated = iCardsService.updateCard(cardDto);
        if (isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Card updated successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto("417", "Update operation failed. Please try again or contact dev team"));
        }
    }

    @DeleteMapping
    public ResponseEntity<ResponseDto> deleteCardDetails(@RequestParam Long customerId) {
        boolean isDeleted = iCardsService.deleteCard(customerId);
        if (isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Card deleted successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto("417", "Delete operation failed. Please try again or contact dev team"));
        }
    }
}
