package com.example.restaurantSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurantSystem.entity.Cuisine;
import com.example.restaurantSystem.service.CuisineService;

@RestController
@RequestMapping("/cuisines")
public class CuisineController {

    private final CuisineService cuisineService;

    public CuisineController(CuisineService cuisineService) {
        this.cuisineService = cuisineService;
    }

    @GetMapping
    public List<Cuisine> getAll() {
        return cuisineService.getAll();
    }

    @PostMapping
    public Cuisine create(@RequestBody Cuisine cuisine) {
        return cuisineService.create(cuisine);
    }
}