package com.sofka.transaction_service.dto;

import java.math.BigDecimal;

public record TransactionRequestDTO(BigDecimal value, Long accountId) {
}
