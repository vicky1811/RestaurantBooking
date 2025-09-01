package com.dineease.dao;

import com.dineease.entity.RestaurantTables;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantTablesRepo extends JpaRepository<RestaurantTables, Long> {
    
    // get all tables of a restaurant
    List<RestaurantTables> findByRestaurant_RestaurantId(Long restaurantId);
    
    // get available tables only for a restaurant
    List<RestaurantTables> findByRestaurant_RestaurantIdAndStatus(Long restaurantId, String status);
}
