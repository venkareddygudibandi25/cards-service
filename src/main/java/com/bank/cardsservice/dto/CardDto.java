package com.bank.cardsservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class CardDto {

    @NotNull(message = "CustomerId cannot be null")
    private Long customerId;

    @NotEmpty(message = "Card Number cannot be empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "CardNumber must be 12 digits")
    private String cardNumber;

    @NotEmpty(message = "Card Type cannot be empty")
    private String cardType;

    @Positive(message = "Total limit should be greater than zero")
    private int totalLimit;

    @PositiveOrZero(message = "Amount used should be equal or greater than zero")
    private int amountUsed;

    @PositiveOrZero(message = "Available amount should be equal or greater than zero")
    private int availableAmount;
}
