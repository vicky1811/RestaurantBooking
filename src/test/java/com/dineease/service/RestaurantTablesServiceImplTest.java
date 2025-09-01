package com.dineease.service;

import com.dineease.dao.RestaurantTablesRepo;
import com.dineease.entity.RestaurantTables;
import com.dineease.entity.Restaurants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RestaurantTablesServiceImplTest {

    @Mock
    private RestaurantTablesRepo tablesRepo;

    @InjectMocks
    private RestaurantTablesServiceImpl tablesService;

    private RestaurantTables table1;
    private RestaurantTables table2;
    private Restaurants restaurant;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        restaurant = new Restaurants();
        restaurant.setRestaurantId(1L);
        restaurant.setName("Test Restaurant");

        table1 = new RestaurantTables();
        table1.setTableId(101L);
        table1.setTableNumber(1);
        table1.setCapacity(4);
        table1.setRestaurant(restaurant);
        table1.setStatus("AVAILABLE");

        table2 = new RestaurantTables();
        table2.setTableId(102L);
        table2.setTableNumber(2);
        table2.setCapacity(6);
        table2.setRestaurant(restaurant);
        table2.setStatus("RESERVED");
    }

    @Test
    void testGetAllTables() {
        when(tablesRepo.findAll()).thenReturn(Arrays.asList(table1, table2));

        List<RestaurantTables> result = tablesService.getAllTables();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(tablesRepo, times(1)).findAll();
    }

    @Test
    void testGetTableById_Found() {
        when(tablesRepo.findById(101L)).thenReturn(Optional.of(table1));

        RestaurantTables result = tablesService.getTableById(101L);

        assertNotNull(result);
        assertEquals(101L, result.getTableId());
        assertEquals(4, result.getCapacity());
        verify(tablesRepo, times(1)).findById(101L);
    }

    @Test
    void testGetTableById_NotFound() {
        when(tablesRepo.findById(999L)).thenReturn(Optional.empty());

        RestaurantTables result = tablesService.getTableById(999L);

        assertNull(result);
        verify(tablesRepo, times(1)).findById(999L);
    }

    @Test
    void testGetTablesByRestaurant() {
        when(tablesRepo.findByRestaurant_RestaurantId(1L)).thenReturn(Arrays.asList(table2, table1));

        List<RestaurantTables> result = tablesService.getTablesByRestaurant(1L);

        assertNotNull(result);
        assertEquals(2, result.size());
        // should be sorted by tableId
        assertEquals(101L, result.get(0).getTableId());
        assertEquals(102L, result.get(1).getTableId());

        verify(tablesRepo, times(1)).findByRestaurant_RestaurantId(1L);
    }

    @Test
    void testGetAvailableTables() {
        when(tablesRepo.findByRestaurant_RestaurantIdAndStatus(1L, "AVAILABLE"))
                .thenReturn(Arrays.asList(table1));

        List<RestaurantTables> result = tablesService.getAvailableTables(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("AVAILABLE", result.get(0).getStatus());

        verify(tablesRepo, times(1))
                .findByRestaurant_RestaurantIdAndStatus(1L, "AVAILABLE");
    }
}