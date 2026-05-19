package com.example.restaurantSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.restaurantSystem.entity.Dish;
import com.example.restaurantSystem.repository.DishRepository;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public List<Dish> getAll() {
        return dishRepository.findAll();
    }

    public Dish create(Dish dish) {
        return dishRepository.save(dish);
    }
}