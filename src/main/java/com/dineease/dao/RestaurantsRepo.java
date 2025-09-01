package com.dineease.dao;


import com.dineease.entity.Restaurants;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantsRepo extends JpaRepository<Restaurants, Long> {
    Optional<Restaurants> findByName(String name);
    List<Restaurants> findByCuisineIgnoreCase(String cuisine);
    List<Restaurants> findByLocationContainingIgnoreCase(String location);
    
}