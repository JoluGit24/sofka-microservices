package com.sofka.transaction_service.controller;

import com.sofka.transaction_service.dto.TransactionDTO;
import com.sofka.transaction_service.dto.TransactionRequestDTO;
import com.sofka.transaction_service.dto.TransactionResponseDTO;
import com.sofka.transaction_service.model.Transaction;
import com.sofka.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> saveTransaction(@RequestBody TransactionRequestDTO transactionRequestDTO) {
        Transaction transaction = transactionService.saveTransaction(transactionRequestDTO);
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO(transaction.getId(), "Movimiento grabado exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO> getTransactionById(@PathVariable Long id) {
        TransactionDTO transaction = transactionService.getTransactionById(id);
        return ResponseEntity.ok(transaction);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> updateTransaction(@PathVariable Long id, @RequestParam BigDecimal balance) {
        transactionService.updateTransaction(id, balance);
        TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO(id, "Movimiento actualizado exitosamente");
        return ResponseEntity.ok(transactionResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping()
    public ResponseEntity<List<TransactionDTO>> getTransactionsByAccountId(@RequestParam Long accountId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByAccountId(accountId);
        if (transactions.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(transactions);
    }

}
