package com.sofka.transaction_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponseDTO {
    private int status;
    private String error;
    private String path;
    private LocalDateTime dateTime;

    public ErrorResponseDTO (int status, String error, String path) {
        this.status = status;
        this.error = error;
        this.path = path;
        this.dateTime = LocalDateTime.now();
    }

}
