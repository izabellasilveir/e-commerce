package com.training.e_commerce.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.training.e_commerce.beans.Order;
import com.training.e_commerce.dto.OrderDTO;
import com.training.e_commerce.repository.OrderRepository;

@Service 
public class OrderService {

    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findOrdersByCustomer(Long customerId) {
        return orderRepository.findOrdersWithItems(customerId);
    }

    public Page<OrderDTO> findOrdersByCustomerId(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return orderRepository.findByCustomerId(customerId, pageable)
            .map(order -> order.toDto(order));
    }
}
