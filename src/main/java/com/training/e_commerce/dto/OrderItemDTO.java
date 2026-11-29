package com.training.e_commerce.dto;

import java.math.BigDecimal;

import com.training.e_commerce.beans.OrderItem;

public class OrderItemDTO {

    private Long id;
    private Long orderId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;

    public OrderItemDTO() {}
    
    public OrderItemDTO(Long id, Long orderId, String productName, Integer quantity, BigDecimal price) {
        this.id = id;
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public static OrderItemDTO fromEntity(OrderItem order) {
        if (order == null) {
            return null;
        }

        return new OrderItemDTO(order.getId(),
                order.getOrder().getId(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice());
    }
}
