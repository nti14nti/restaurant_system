package com.example.restaurantSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurantSystem.entity.Order;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}

