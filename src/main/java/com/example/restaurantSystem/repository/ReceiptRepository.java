package com.example.restaurantSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurantSystem.entity.Receipt;

import java.util.Optional;

public interface ReceiptRepository
        extends JpaRepository<Receipt, Long> {

        Optional<Receipt> findByOrderId(Long orderId);
}

