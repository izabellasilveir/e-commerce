package com.training.e_commerce.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.training.e_commerce.dto.OrderDTO;
import com.training.e_commerce.repository.OrderRepository;

@Service 
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<OrderDTO> findOrdersByCustomer(Long customerId) {
        return orderRepository.findOrdersWithItems(customerId).stream().map(OrderDTO::fromEntity)
                .toList();
    }

    public Slice<OrderDTO> findOrdersByCustomerId(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return orderRepository.findByCustomerId(customerId, pageable)
                .map(OrderDTO::fromEntity);
    }
}
