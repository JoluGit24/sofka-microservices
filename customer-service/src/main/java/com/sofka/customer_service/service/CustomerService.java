package com.sofka.customer_service.service;

import com.sofka.customer_service.dto.CustomerDTO;
import com.sofka.customer_service.exception.CustomerNotFoundException;
import com.sofka.customer_service.messaging.CustomerMessageProducer;
import com.sofka.customer_service.model.Customer;
import com.sofka.customer_service.respository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMessageProducer customerMessageProducer;

    public Customer saveCustomer(CustomerDTO customerDTO){
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setGender(customerDTO.getGender());
        customer.setAge(customerDTO.getAge());
        customer.setIdentification(customerDTO.getIdentification());
        customer.setAddress(customerDTO.getAddress());
        customer.setPhone(customerDTO.getPhone());

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String cryptPassword = encoder.encode(customerDTO.getPassword());
        customer.setPassword(cryptPassword);

        customer.setStatus(customerDTO.getStatus());
        return customerRepository.save(customer);
    }

    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(customer -> new CustomerDTO(
                        customer.getId(),
                        customer.getName(),
                        customer.getGender(),
                        customer.getAge(),
                        customer.getIdentification(),
                        customer.getAddress(),
                        customer.getPhone(),
                        null,
                        customer.getStatus()
                ))
                .toList();
    }

    public CustomerDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        return new CustomerDTO(
                customer.getId(),
                customer.getName(),
                customer.getGender(),
                customer.getAge(),
                customer.getIdentification(),
                customer.getAddress(),
                customer.getPhone(),
                null,
                customer.getStatus()
        );
    }

    public void updateCustomer(Long id, CustomerDTO customerDTO) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        if (StringUtils.hasText(customerDTO.getName())) customer.setName(customerDTO.getName());
        if (customerDTO.getGender() != null) customer.setGender(customerDTO.getGender());
        if (customerDTO.getAge() != null) customer.setAge(customerDTO.getAge());
        if (customerDTO.getIdentification()!=null && !customerDTO.getIdentification().equals(customer.getIdentification())){
            customer.setIdentification(customerDTO.getIdentification());
        }
        if (StringUtils.hasText(customerDTO.getAddress())) customer.setAddress(customerDTO.getAddress());
        if (StringUtils.hasText(customerDTO.getPhone())) customer.setPhone(customerDTO.getPhone());

        if (customerDTO.getStatus() != null && customerDTO.getStatus()!=customer.getStatus()){
            customer.setStatus(customerDTO.getStatus());
            try{
                customerMessageProducer.sendMessageChangeStatus(customer.getId(), customer.getStatus());
            }catch (Exception e) {
                log.error("Error al enviar mensaje de cambio de estado a cuentas del cliente ID {}: {}", customer.getId(), e.getMessage());
            }

        }

        customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new CustomerNotFoundException(id);
        }
        customerRepository.deleteById(id);

        try{
            customerMessageProducer.sendMessageDelete(id);
        }catch (Exception e){
            log.error("Error al enviar mensaje de eliminación de cuentas del cliente ID {}: {}", id, e.getMessage());
        }
    }

}
