package com.training.e_commerce.beans;

import java.math.BigDecimal;

import com.training.e_commerce.dto.OrderItemDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;

    private String productName;

    private Integer quantity;

    private BigDecimal price;

    public OrderItemDTO toDTO(OrderItem orderItem) {
        OrderItemDTO dto = new OrderItemDTO();
        
        dto.setId(this.id);
        dto.setOrder(this.order.toDto(order));
        dto.setProductName(this.productName);
        dto.setQuantity(this.quantity);
        dto.setPrice(this.price);
        
        return dto;
    }
}