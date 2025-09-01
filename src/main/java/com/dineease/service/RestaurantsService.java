package com.dineease.service;

import java.util.List;

import com.dineease.entity.Restaurants;

public interface RestaurantsService {
    public List<Restaurants> getAllRestaurants();
    public Restaurants getRestaurantById(Long id);
}
