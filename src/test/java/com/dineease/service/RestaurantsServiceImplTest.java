package com.dineease.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.dineease.dao.RestaurantsRepo;
import com.dineease.entity.Restaurants;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class RestaurantsServiceImplTest {

    @Mock
    private RestaurantsRepo restaurantRepository;

    @InjectMocks
    private RestaurantsServiceImpl restaurantService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllRestaurants() {
        // arrange
        Restaurants r1 = new Restaurants();
        r1.setRestaurantId(1L);
        r1.setName("BBQ Nation");

        Restaurants r2 = new Restaurants();
        r2.setRestaurantId(2L);
        r2.setName("Dominos");

        when(restaurantRepository.findAll()).thenReturn(Arrays.asList(r1, r2));

        // act
        List<Restaurants> result = restaurantService.getAllRestaurants();

        // assert
        assertEquals(2, result.size());
        assertEquals("BBQ Nation", result.get(0).getName());
        verify(restaurantRepository, times(1)).findAll();
    }

    @Test
    void testGetRestaurantById_Found() {
        Restaurants r1 = new Restaurants();
        r1.setRestaurantId(1L);
        r1.setName("KFC");

        when(restaurantRepository.findById(1L)).thenReturn(Optional.of(r1));

        Restaurants result = restaurantService.getRestaurantById(1L);

        assertNotNull(result);
        assertEquals("KFC", result.getName());
        verify(restaurantRepository, times(1)).findById(1L);
    }

    @Test
    void testGetRestaurantById_NotFound() {
        when(restaurantRepository.findById(99L)).thenReturn(Optional.empty());

        Restaurants result = restaurantService.getRestaurantById(99L);

        assertNull(result);
        verify(restaurantRepository, times(1)).findById(99L);
    }
}
