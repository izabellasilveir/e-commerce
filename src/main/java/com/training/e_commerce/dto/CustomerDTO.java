package com.training.e_commerce.dto;

import com.training.e_commerce.beans.Customer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private Long id;

    private String name;

    private String email;

    public static CustomerDTO fromEntity(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDTO(customer.getId(), customer.getName(), customer.getEmail());
    }
}
