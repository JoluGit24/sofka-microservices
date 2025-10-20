package com.sofka.customer_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sofka.customer_service.enums.GenderType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CustomerDTO {

    private Long customerId;
    private String name;
    private GenderType gender;
    private Integer age;
    private String identification;
    private String address;
    private String phone;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private Boolean status;

}
