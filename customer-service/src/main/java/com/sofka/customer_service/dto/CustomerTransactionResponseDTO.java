package com.sofka.customer_service.dto;

import java.math.BigDecimal;

public record CustomerTransactionResponseDTO(String Fecha, String Cliente, String Numero_Cuenta,
                                             String Tipo, BigDecimal Saldo_Inicial, Boolean Estado,
                                             BigDecimal Movimiento, BigDecimal Saldo_Disponible) {
}
