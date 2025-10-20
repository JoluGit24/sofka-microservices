package com.sofka.customer_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionDTO(Long id, LocalDateTime dateTime, String transactionType,
                             BigDecimal value, BigDecimal balance, Long accountId) {
}
