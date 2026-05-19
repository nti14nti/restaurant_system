package com.example.restaurantSystem.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurantSystem.entity.Order;
import com.example.restaurantSystem.entity.Receipt;
import com.example.restaurantSystem.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Receipt create(@RequestBody Order order) {
        return orderService.createOrder(order);
    }

    @DeleteMapping("/{orderId}/dish/{dishId}")
    public void removeDishFromOrder(
            @PathVariable Long orderId,
            @PathVariable Long dishId) {
        orderService.removeDishFromOrder(orderId, dishId);
    }
}