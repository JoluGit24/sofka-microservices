package com.sofka.transaction_service.repository;

import com.sofka.transaction_service.model.Account;
import com.sofka.transaction_service.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findAccountsByCustomerId(Long customerId);

    @Query("SELECT DISTINCT a FROM Account a JOIN a.transactions t WHERE a.customerId = :customerId AND t.dateTime BETWEEN :start AND :end")
    List<Account> findAccountsWithTransactionsInDateRange(Long customerId, LocalDateTime start, LocalDateTime end);
}
