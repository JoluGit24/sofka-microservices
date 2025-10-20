package com.sofka.customer_service.messaging;

import com.sofka.customer_service.dto.CustomerMessageDTO;
import com.sofka.customer_service.model.Customer;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerMessageProducer {

    private final RabbitTemplate rabbitTemplate;

    public CustomerMessageProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessageChangeStatus(Long customerId, Boolean status){
        CustomerMessageDTO customerMessageDTO = new CustomerMessageDTO(
                customerId, "customer.status.changed", status);
        rabbitTemplate.convertAndSend("statusQueue", customerMessageDTO);
    }

    public void sendMessageDelete(Long customerId){
        CustomerMessageDTO customerMessageDTO = new CustomerMessageDTO(
                customerId, "customer.delete", Boolean.FALSE);
        rabbitTemplate.convertAndSend("deleteQueue", customerMessageDTO);
    }

}
