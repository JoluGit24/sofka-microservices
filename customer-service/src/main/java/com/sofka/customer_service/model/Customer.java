package com.sofka.customer_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customer")
@PrimaryKeyJoinColumn(name = "customer_id")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends Person {

    @JsonIgnore
    private String password;

    private Boolean status;

}
