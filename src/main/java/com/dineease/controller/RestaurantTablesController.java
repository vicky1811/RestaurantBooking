package com.dineease.controller;

import com.dineease.entity.RestaurantTables;
import com.dineease.service.RestaurantTablesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
@CrossOrigin("*")
public class RestaurantTablesController {

    @Autowired
    private RestaurantTablesService tablesService;

    // get all tables
    @GetMapping
    public List<RestaurantTables> getAllTables() {
        return tablesService.getAllTables();
    }

    // get single table
    @GetMapping("/{id}")
    public RestaurantTables getTableById(@PathVariable Long id) {
        return tablesService.getTableById(id);
    }

    // get all tables for a restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public List<RestaurantTables> getTablesByRestaurant(@PathVariable Long restaurantId) {
        return tablesService.getTablesByRestaurant(restaurantId);
    }

    // get available tables for a restaurant
    @GetMapping("/restaurant/{restaurantId}/available")
    public List<RestaurantTables> getAvailableTables(@PathVariable Long restaurantId) {
        return tablesService.getAvailableTables(restaurantId);
    }
}