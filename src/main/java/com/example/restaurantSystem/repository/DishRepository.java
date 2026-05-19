package com.example.restaurantSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurantSystem.entity.Dish;

public interface DishRepository
        extends JpaRepository<Dish, Long> {
}