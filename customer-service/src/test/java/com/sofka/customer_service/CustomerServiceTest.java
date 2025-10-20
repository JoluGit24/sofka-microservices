package com.sofka.customer_service;

import com.sofka.customer_service.dto.CustomerDTO;
import com.sofka.customer_service.enums.GenderType;
import com.sofka.customer_service.exception.CustomerNotFoundException;
import com.sofka.customer_service.exception.InvalidGenderException;
import com.sofka.customer_service.respository.CustomerRepository;
import com.sofka.customer_service.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.when;


public class CustomerServiceTest {

    @InjectMocks
    private CustomerService customerService;

    @Mock
    private CustomerRepository customerRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCustomerNotFound() {
        when(customerRepository.findById(789L)).thenReturn(Optional.empty());

        Exception ex = assertThrows(CustomerNotFoundException.class, () -> customerService.getCustomerById(789L));
        assertEquals("Cliente con ID 789 no encontrado", ex.getMessage());
    }

    @Test
    void testInvalidGender() {
        Exception exception = assertThrows(InvalidGenderException.class, () -> {
            String invalidGender = "Desconocido";

            GenderType gender = GenderType.from(invalidGender);
            CustomerDTO dto = new CustomerDTO(
                    null,
                    "Dj mock",
                    gender,
                    18,
                    "987654321",
                    "Centro",
                    "0123456789",
                    "passcont",
                    true
            );
            customerService.saveCustomer(dto);
        });

        assertEquals("Genero no valido: Desconocido", exception.getMessage());
    }
}