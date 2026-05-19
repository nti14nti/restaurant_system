package com.example.restaurantSystem.service;

import org.springframework.stereotype.Service;

import com.example.restaurantSystem.entity.*;

import com.example.restaurantSystem.repository.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final DishRepository dishRepository;
    private final ReceiptRepository receiptRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
            DishRepository dishRepository,
            ReceiptRepository receiptRepository,
            OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.dishRepository = dishRepository;
        this.receiptRepository = receiptRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public Receipt createOrder(Order order) {

        double total = 0;

        for (OrderItem item : order.getItems()) {

            Dish dish = dishRepository.findById(item.getDish().getId())
                    .orElseThrow(() -> new RuntimeException("Dish not found"));

   
            item.setDish(dish);

      
            item.setOrder(order);

            total += dish.getPrice() * item.getQuantity();
        }

        order.setTotalPrice(total);

  
        Order savedOrder = orderRepository.save(order);

        // Create receipt
        Receipt receipt = new Receipt();
        receipt.setOrder(savedOrder);
        receipt.setTotalPrice(total);
        receipt.setCustomerName("Client");

        return receiptRepository.save(receipt);
    }

public void removeDishFromOrder(Long orderId, Long dishId) {

    Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));

    OrderItem itemToRemove = order.getItems()
            .stream()
            .filter(i -> i.getDish().getId().equals(dishId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Dish not found"));

    order.getItems().remove(itemToRemove);
    orderItemRepository.delete(itemToRemove);

    // 1️⃣ Recalculate order total
    double total = 0;

    for (OrderItem i : order.getItems()) {
        total += i.getDish().getPrice() * i.getQuantity();
    }

    order.setTotalPrice(total);

    Receipt receipt = receiptRepository.findByOrderId(orderId)
            .orElseThrow(() -> new RuntimeException("Receipt not found"));

    receipt.setTotalPrice(total);

    receiptRepository.save(receipt);
}
}