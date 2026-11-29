package com.training.e_commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.training.e_commerce.beans.Customer;

public class OrderDTO {

    private Long id;

    private Customer customer;

    private LocalDateTime createdAt;

    private BigDecimal total;

    private List<OrderItemDTO> items;

    public OrderDTO() {}

    public OrderDTO(Long id, Customer customer, LocalDateTime createdAt, BigDecimal total, List<OrderItemDTO> items) {
        this.id = id;
        this.customer = customer;
        this.createdAt = createdAt;
        this.total = total;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }

    
}
