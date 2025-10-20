package com.sofka.transaction_service.exception;

public class TransactionNotFoundException extends RuntimeException {

    public TransactionNotFoundException(Long id){
        super("Movimiento con Id " + id + " no encontrado");
    }

    public TransactionNotFoundException(String message) {
        super(message);
    }
}
