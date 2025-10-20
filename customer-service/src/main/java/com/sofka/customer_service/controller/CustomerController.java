package com.sofka.customer_service.controller;

import com.sofka.customer_service.dto.CustomerDTO;
import com.sofka.customer_service.dto.CustomerResponseDTO;
import com.sofka.customer_service.dto.CustomerTransactionResponseDTO;
import com.sofka.customer_service.messaging.CustomerMessageProducer;
import com.sofka.customer_service.model.Customer;
import com.sofka.customer_service.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponseDTO saveCustomer(@RequestBody CustomerDTO customerDTO){
        Customer customer = customerService.saveCustomer(customerDTO);
        return new CustomerResponseDTO(customer.getId(), "Cliente grabado exitosamente");
    }

    @GetMapping
    public List<CustomerDTO> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerDTO getCustomerById(@PathVariable Long id){
        return customerService.getCustomerById(id);
    }

    @PatchMapping("/{id}")
    public CustomerResponseDTO updateCustomer(@PathVariable Long id, @RequestBody CustomerDTO customerDTO){
        customerService.updateCustomer(id, customerDTO);
        return new CustomerResponseDTO(id, "Cliente actualizado exitosamente");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable Long id){
        customerService.deleteCustomer(id);
    }

}
