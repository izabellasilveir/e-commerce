package com.training.e_commerce.dto;

import java.math.BigDecimal;

public class OrderItemDTO {

    private Long id;
    private OrderDTO order;
    private String productName;
    private Integer quantity;
    private BigDecimal price;

    public OrderItemDTO() {}
    
    public OrderItemDTO(Long id, OrderDTO order, String productName, Integer quantity, BigDecimal price) {
        this.id = id;
        this.order = order;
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
    
    public OrderDTO getOrder() {
        return order;
    }
    
    public void setOrder(OrderDTO order) {
        this.order = order;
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


}
