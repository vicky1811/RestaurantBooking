package com.dineease.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dineease.dao.RestaurantTablesRepo;
import com.dineease.entity.RestaurantTables;
import com.dineease.entity.Restaurants;

@Service
public class RestaurantTablesServiceImpl implements RestaurantTablesService {

    @Autowired
    private RestaurantTablesRepo tablesRepo;

    @Override
    public List<RestaurantTables> getAllTables() {
        return tablesRepo.findAll();
    }

    @Override
    public RestaurantTables getTableById(Long id) {
        Optional<RestaurantTables> table = tablesRepo.findById(id);
        return table.orElse(null);
    }

    @Override
    public List<RestaurantTables> getTablesByRestaurant(Long restaurantId) {
         List<RestaurantTables> tables=tablesRepo.findByRestaurant_RestaurantId(restaurantId);
        return tables.stream()
        		.sorted(Comparator.comparing(RestaurantTables::getTableId))
        		.collect(Collectors.toList());
    }

    @Override
    public List<RestaurantTables> getAvailableTables(Long restaurantId) {
        return tablesRepo.findByRestaurant_RestaurantIdAndStatus(restaurantId, "AVAILABLE");
    }
}