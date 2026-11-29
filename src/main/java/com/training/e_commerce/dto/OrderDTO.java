package com.training.e_commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.training.e_commerce.beans.Order;

public class OrderDTO {

    private Long id;

    private CustomerDTO customer;

    private LocalDateTime createdAt;

    private BigDecimal total;

    private List<OrderItemDTO> items;

    public OrderDTO() {}

    public OrderDTO(Long id, CustomerDTO customer,LocalDateTime createdAt, BigDecimal total, List<OrderItemDTO> items) {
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

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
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

    public static OrderDTO fromEntity(Order order) {
        if (order == null) {
            return null;
        }
        return new OrderDTO(order.getId(),
                CustomerDTO.fromEntity(order.getCustomer()),
                order.getCreatedAt(),
                order.getTotal(),
                order.getItems().stream().map(OrderItemDTO::fromEntity).collect(Collectors.toList()));
    }

    
}
