package com.sofka.transaction_service.controller;

import com.sofka.transaction_service.dto.AccountDTO;
import com.sofka.transaction_service.dto.AccountResponseDTO;
import com.sofka.transaction_service.model.Account;
import com.sofka.transaction_service.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO saveAccount(@RequestBody AccountDTO accountDTO){
        Account account = accountService.saveAccount(accountDTO);
        return new AccountResponseDTO(account.getId(), "Cuenta grabada exitosamente");
    }

    @GetMapping
    public List<AccountDTO> getAllAccounts(){
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public AccountDTO getAccountById(@PathVariable Long id){
        return accountService.getAccountById(id);
    }

    @PatchMapping("/{id}")
    public AccountResponseDTO updateAccount(@PathVariable Long id, @RequestBody AccountDTO accountDTO){
        accountService.updateAccount(id, accountDTO);
        return new AccountResponseDTO(id, "Cuenta actualizada exitosamente");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
    }

    @GetMapping("/reporte")
    public List<AccountDTO> findAccountsWithTransactionsInDateRange(@RequestParam Long customerId,
                                                                    @RequestParam String startDate,
                                                                    @RequestParam String endDate){
        LocalDate startD = LocalDate.parse(startDate);
        LocalDate endD = LocalDate.parse(endDate);
        return accountService.findAccountsWithTransactionsInDateRange(customerId, startD, endD);
    }
}
