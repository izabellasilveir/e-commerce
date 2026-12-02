package com.training.e_commerce.service;

import org.springframework.stereotype.Service;

import com.training.e_commerce.repository.CustomerRepository;

@Service 
public class CustomerService {
    
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

}
