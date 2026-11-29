package com.training.e_commerce.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.e_commerce.dto.OrderDTO;
import com.training.e_commerce.service.OrderService;

@RestController 
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<OrderDTO> getOrdersByCustomerId(@PathVariable Long customerId) {
        orderService.findOrdersByCustomer(customerId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public Page<OrderDTO> getOrdersPageable(@RequestParam Long customerId, 
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return orderService.findOrdersByCustomerId(customerId, page, size);
    }

}
