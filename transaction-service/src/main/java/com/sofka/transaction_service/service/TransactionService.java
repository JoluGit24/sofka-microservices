package com.sofka.transaction_service.service;

import com.sofka.transaction_service.dto.AccountDTO;
import com.sofka.transaction_service.dto.TransactionDTO;
import com.sofka.transaction_service.dto.TransactionRequestDTO;
import com.sofka.transaction_service.enums.TransactionType;
import com.sofka.transaction_service.exception.AccountNotFoundException;
import com.sofka.transaction_service.exception.TransactionNotFoundException;
import com.sofka.transaction_service.model.Account;
import com.sofka.transaction_service.model.Transaction;
import com.sofka.transaction_service.repository.AccountRepository;
import com.sofka.transaction_service.repository.TransactionRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.query.InvalidJpaQueryMethodException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public Transaction saveTransaction(TransactionRequestDTO transactionRequestDTO) {

        if(transactionRequestDTO.value()==null){
            throw new IllegalArgumentException("El valor es requerido");
        }
        if(transactionRequestDTO.value().compareTo(BigDecimal.ZERO)==0){
            throw new IllegalArgumentException("El valor del movimiento no puede ser cero");
        }

        Long accountId = transactionRequestDTO.accountId();
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        Transaction transaction = new Transaction();
        transaction.setDateTime(LocalDateTime.now());

        BigDecimal lastBalance = account.getTransactions().stream()
                .sorted(Comparator.comparing(Transaction::getDateTime).reversed())
                .findFirst()
                .map(Transaction::getBalance)
                .orElse(null);

        if(lastBalance!=null){
            if(lastBalance.compareTo(BigDecimal.ZERO)==0){
                throw new IllegalArgumentException("Saldo no disponible");
            }
        } else {
            lastBalance = account.getInitialBalance();
        }

        BigDecimal newBalance;
        BigDecimal value = transactionRequestDTO.value().setScale(2, RoundingMode.HALF_UP);
        if (value.compareTo(BigDecimal.ZERO) > 0) {
            transaction.setTransactionType(TransactionType.Deposito);
        } else {
            transaction.setTransactionType(TransactionType.Retiro);
        }
        if (lastBalance.add(value).compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Fondos insuficientes para realizar el retiro");
        } else {
            newBalance = lastBalance.add(value);
        }

        transaction.setValue(transactionRequestDTO.value());
        transaction.setBalance(newBalance);
        transaction.setAccount(account);

        return transactionRepository.save(transaction);
    }

    public List<TransactionDTO> getTransactionsByAccountId(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        List<Transaction> transactions = transactionRepository.findTransactionsByAccount(account);

        return transactions.stream()
                .map(transaction -> new TransactionDTO(
                                transaction.getId(),
                                transaction.getDateTime(),
                                transaction.getTransactionType(),
                                transaction.getValue(),
                                transaction.getBalance(),
                                null
                        )
                ).toList();
    }

    public TransactionDTO getTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(id));
        return new TransactionDTO(
                transaction.getId(),
                transaction.getDateTime(),
                transaction.getTransactionType(),
                transaction.getValue(),
                transaction.getBalance(),
                transaction.getAccount().getId()
        );
    }


    public void updateTransaction(Long id, BigDecimal balance) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(id));
        if(balance!=null){
            transaction.setBalance(balance.setScale(2, RoundingMode.HALF_UP));
            transactionRepository.save(transaction);
        }

    }

    public void deleteTransaction(Long id) {
        if (!transactionRepository.existsById(id)) {
            throw new TransactionNotFoundException(id);
        }
        transactionRepository.deleteById(id);
    }

}
