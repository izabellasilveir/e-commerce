package com.training.e_commerce.beans;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.training.e_commerce.dto.OrderDTO;
import com.training.e_commerce.dto.OrderItemDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;

    private LocalDateTime createdAt;

    private BigDecimal total;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items;

    public OrderDTO toDto(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(this.id);
        dto.setCustomer(this.customer);
        dto.setCreatedAt(this.createdAt);
        dto.setTotal(this.total);

        List<OrderItemDTO> listItems = this.items.stream()
            .map(bean -> new OrderItem().toDTO(bean))
            .collect(Collectors.toList());
        dto.setItems(listItems);
        
        return dto;
    }
}