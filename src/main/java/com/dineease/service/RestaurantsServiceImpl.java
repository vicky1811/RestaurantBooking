package com.dineease.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dineease.dao.RestaurantsRepo;
import com.dineease.entity.Restaurants;
@Service
public class RestaurantsServiceImpl implements RestaurantsService{
	
	@Autowired
	private RestaurantsRepo restaurantRepository;

	@Override
	public List<Restaurants> getAllRestaurants() {
		return restaurantRepository.findAll();
		
		
	}

	@Override
	public Restaurants getRestaurantById(Long id) {
		// TODO Auto-generated method stub
		
		Optional<Restaurants> restaurant=restaurantRepository.findById(id);
		if(restaurant.isPresent()) {
			return restaurant.get();
		}
		return null;
	}

}
