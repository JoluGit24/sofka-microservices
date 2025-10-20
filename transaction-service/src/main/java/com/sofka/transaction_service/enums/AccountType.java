package com.sofka.transaction_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.sofka.transaction_service.exception.InvalidAccountException;

public enum AccountType {
    Ahorros,
    Corriente;

    @JsonCreator
    public static AccountType from(String value) {
        for (AccountType type : AccountType.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new InvalidAccountException("Tipo de cuenta no valido: " + value);
    }
}
