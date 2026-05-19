package com.example.restaurantSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurantSystem.entity.Order;
import com.example.restaurantSystem.entity.Receipt;
import com.example.restaurantSystem.service.OrderService;
import com.example.restaurantSystem.service.ReceiptService;

@RestController
@RequestMapping("/receipts")
public class ReceiptController {

    private final ReceiptService receiptService;
    private final OrderService OrderService;

    public ReceiptController(ReceiptService receiptService, OrderService orderService) {
        this.receiptService = receiptService;
        this.OrderService = orderService;
    }

    @GetMapping
    public List<Receipt> getAll() {
        return receiptService.getAll();
    }

    @PostMapping
    public Receipt create(@RequestBody Order order) {
        return OrderService.createOrder(order);
    }
}