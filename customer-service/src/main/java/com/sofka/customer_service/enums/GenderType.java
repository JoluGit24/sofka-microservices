package com.sofka.customer_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.sofka.customer_service.exception.InvalidGenderException;

public enum GenderType {
    Masculino,
    Femenino;

    @JsonCreator
    public static GenderType from(String value) {
        for (GenderType type : GenderType.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new InvalidGenderException("Genero no valido: " + value);
    }
}
