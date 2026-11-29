package com.training.e_commerce.controller;

import org.springframework.data.domain.Slice;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.e_commerce.dto.OrderDTO;
import com.training.e_commerce.service.OrderService;

@RestController 
@RequestMapping("/order")
@EnableSpringDataWebSupport(
    pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO
)
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("")
    public Slice<OrderDTO> getOrdersPageable(@RequestParam(name = "customerId") Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return orderService.findOrdersByCustomerId(customerId, page, size);
    }

}
