package com.sofka.transaction_service.service;

import com.sofka.transaction_service.dto.AccountDTO;
import com.sofka.transaction_service.dto.TransactionDTO;
import com.sofka.transaction_service.exception.AccountNotFoundException;
import com.sofka.transaction_service.model.Account;
import com.sofka.transaction_service.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionService transactionService;

    public Account saveAccount(AccountDTO accountDTO){
        Account account = new Account();
        account.setAccountNumber(accountDTO.getAccountNumber());
        account.setAccountType(accountDTO.getAccountType());
        account.setInitialBalance(accountDTO.getInitialBalance());
        account.setStatus(accountDTO.getStatus());
        account.setCustomerId(accountDTO.getCustomerId());
        return accountRepository.save(account);
    }

    public List<AccountDTO> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(account -> new AccountDTO(
                        account.getId(),
                        account.getAccountNumber(),
                        account.getAccountType(),
                        account.getInitialBalance(),
                        account.getStatus(),
                        account.getCustomerId(),
                        null
                ))
                .toList();
    }

    public AccountDTO getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        List<TransactionDTO> transactionsDTO = account.getTransactions() != null
                ? account.getTransactions().stream()
                .map(transaction -> new TransactionDTO(
                        transaction.getId(),
                        transaction.getDateTime(),
                        transaction.getTransactionType(),
                        transaction.getValue(),
                        transaction.getBalance(),
                        null
                ))
                .collect(Collectors.toList())
                : null;

        return new AccountDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getInitialBalance(),
                account.getStatus(),
                account.getCustomerId(),
                transactionsDTO
        );
    }

    public List<AccountDTO> getSimpleAccountByCustomerId(Long customerId) {
        return accountRepository.findAccountsByCustomerId(customerId).stream()
                .map(account -> new AccountDTO(
                        account.getId(),
                        account.getAccountNumber(),
                        account.getAccountType(),
                        account.getInitialBalance(),
                        account.getStatus(),
                        account.getCustomerId(),
                        null
                ))
                .toList();
    }

    public List<AccountDTO> findAccountsWithTransactionsInDateRange(Long customerId,
                                                                     LocalDate startDate,
                                                                     LocalDate endDate) {

        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(LocalTime.MAX);

        return accountRepository.findAccountsWithTransactionsInDateRange(customerId, startDateTime, endDateTime)
                .stream()
                .map(account -> {
                    List<TransactionDTO> transactionDTOS = transactionService
                            .getTransactionsByAccountId(account.getId()).stream()
                            .filter(transactionDTO -> {
                                LocalDateTime transactionDate = transactionDTO.dateTime();
                                return !transactionDate.isBefore(startDateTime) && !transactionDate.isAfter(endDateTime);
                            })
                            .toList();

                    return new AccountDTO(
                            account.getId(),
                            account.getAccountNumber(),
                            account.getAccountType(),
                            account.getInitialBalance(),
                            account.getStatus(),
                            account.getCustomerId(),
                            transactionDTOS
                    );
                })
                .toList();
    }

    public void updateAccount(Long id, AccountDTO accountDTO) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        if (accountDTO.getAccountNumber()!=null && !accountDTO.getAccountNumber().equals(account.getAccountNumber())) {
            account.setAccountNumber(accountDTO.getAccountNumber());
        }
        if (accountDTO.getAccountType()!=null) account.setAccountType(accountDTO.getAccountType());
        if (accountDTO.getInitialBalance() != null) account.setInitialBalance(accountDTO.getInitialBalance());
        if (accountDTO.getStatus() != null){
            account.setStatus(accountDTO.getStatus());
        }

        accountRepository.save(account);
    }

    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new AccountNotFoundException(id);
        }
        accountRepository.deleteById(id);
    }

}
