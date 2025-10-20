package com.sofka.transaction_service.messaging;

import com.sofka.transaction_service.dto.AccountDTO;
import com.sofka.transaction_service.dto.CustomerMessageDTO;
import com.sofka.transaction_service.model.Account;
import com.sofka.transaction_service.service.AccountService;
import com.sofka.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerMessageConsumer {

    private final AccountService accountService;

    @RabbitListener(queues = "statusQueue")
    public void consumeMessageStatus(CustomerMessageDTO customerMessageDTO){
        accountService
                .getSimpleAccountByCustomerId(customerMessageDTO.customerId())
                .stream()
                .forEach(accountDTO -> {
                    accountDTO.setStatus(customerMessageDTO.status());
                    accountService.updateAccount(accountDTO.getId(), accountDTO);
                });
        System.out.println("Message received from StatusQueue "+customerMessageDTO.event());
    }

    @RabbitListener(queues = "deleteQueue")
    public void consumeMessageDelete(CustomerMessageDTO customerMessageDTO){
        accountService
                .getSimpleAccountByCustomerId(customerMessageDTO.customerId())
                .stream()
                .forEach(accountDTO -> accountService.deleteAccount(accountDTO.getId()));
        System.out.println("Message received from DeleteQueue "+customerMessageDTO.event());
    }

}
