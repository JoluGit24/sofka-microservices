package com.sofka.customer_service.service;

import com.sofka.customer_service.client.TransactionClient;
import com.sofka.customer_service.dto.AccountDTO;
import com.sofka.customer_service.dto.CustomerTransactionResponseDTO;
import com.sofka.customer_service.exception.CustomerNotFoundException;
import com.sofka.customer_service.model.Customer;
import com.sofka.customer_service.respository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final CustomerRepository customerRepository;
    private final TransactionClient transactionClient;

    public List<CustomerTransactionResponseDTO> getReportByClientIdAndDateRange(Long id, String startDate, String endDate){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        List<AccountDTO> accountTransactions = transactionClient.getAccountTransactions(
                customer.getId(), startDate, endDate);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return accountTransactions.stream()
                .flatMap(accountDTO -> accountDTO.getTransactionsDTO().stream()
                        .map(transactionDTO -> new CustomerTransactionResponseDTO(
                                transactionDTO.dateTime().format(formatter),
                                customer.getName(),
                                accountDTO.getAccountNumber(),
                                accountDTO.getAccountType(),
                                accountDTO.getInitialBalance(),
                                accountDTO.getStatus(),
                                transactionDTO.value(),
                                transactionDTO.balance())
                        )
                ).toList();
    }

}
