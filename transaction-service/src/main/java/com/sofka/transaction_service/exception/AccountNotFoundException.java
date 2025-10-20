package com.sofka.transaction_service.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(Long id){
        super("Cuenta con id " + id + " no encontrado");
    }

    public AccountNotFoundException(String message) {
        super(message);
    }
}
