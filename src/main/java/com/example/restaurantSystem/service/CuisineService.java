package com.example.restaurantSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.restaurantSystem.entity.Cuisine;
import com.example.restaurantSystem.repository.CuisineRepository;

@Service
public class CuisineService {

    private final CuisineRepository cuisineRepository;

    public CuisineService(CuisineRepository cuisineRepository) {
        this.cuisineRepository = cuisineRepository;
    }

    public List<Cuisine> getAll() {
        return cuisineRepository.findAll();
    }

    public Cuisine create(Cuisine cuisine) {
        return cuisineRepository.save(cuisine);
    }
}