package com.dineease.service;

import com.dineease.entity.RestaurantTables;

import java.util.List;


public interface RestaurantTablesService {
    List<RestaurantTables> getAllTables();
    RestaurantTables getTableById(Long id);
    List<RestaurantTables> getTablesByRestaurant(Long restaurantId);
    List<RestaurantTables> getAvailableTables(Long restaurantId);
}