package com.sofka.transaction_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sofka.transaction_service.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionDTO(Long id, LocalDateTime dateTime, TransactionType transactionType,
                             BigDecimal value, BigDecimal balance,
                             @JsonInclude(JsonInclude.Include.NON_NULL) Long accountId) {
}
