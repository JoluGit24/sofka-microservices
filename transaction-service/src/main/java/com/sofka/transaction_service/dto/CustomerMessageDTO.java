package com.sofka.transaction_service.dto;

public record CustomerMessageDTO(Long customerId, String event, Boolean status) {
}
