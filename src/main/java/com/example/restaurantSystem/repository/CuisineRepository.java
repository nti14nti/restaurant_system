package com.example.restaurantSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurantSystem.entity.Cuisine;

public interface CuisineRepository
        extends JpaRepository<Cuisine, Long> {
}