package com.sofka.transaction_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sofka.transaction_service.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountDTO{

    private Long id;
    private String accountNumber;
    private AccountType accountType;
    private BigDecimal initialBalance;
    private Boolean status;
    private Long customerId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<TransactionDTO> transactionsDTO;
}