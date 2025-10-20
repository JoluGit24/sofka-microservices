package com.sofka.customer_service.dto;

public record CustomerMessageDTO(Long customerId, String event, Boolean status) {
}
