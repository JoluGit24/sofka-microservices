package com.sofka.customer_service.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("Cliente con ID " + id + " no encontrado");
    }

}
