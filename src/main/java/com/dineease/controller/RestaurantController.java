package com.dineease.controller;

import com.dineease.entity.Restaurants;
import com.dineease.service.RestaurantsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
@CrossOrigin("*")
public class RestaurantController {

    @Autowired
    private RestaurantsService restaurantsService;

    // Get all restaurants (with pagination if needed later)
    @GetMapping
    
    public List<Restaurants> getAllRestaurants() {
        return restaurantsService.getAllRestaurants();
    }

    // Get single restaurant by id
    @GetMapping("/{id}")
    public Restaurants getRestaurantById(@PathVariable Long id) {
        return restaurantsService.getRestaurantById(id);
    }
}