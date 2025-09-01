package com.dineease.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dineease.dto.ReservationsDetailsProjection;
import com.dineease.service.ReservationsService;


@RestController
@RequestMapping("/api/owners")
@CrossOrigin("*")
public class OwnerController {
	
	@Autowired
    private  ReservationsService reservationService;
    @GetMapping("/{ownerId}/reservations")
    public ResponseEntity<List<ReservationsDetailsProjection>> getOwnerReservations(@PathVariable Long ownerId) {
        return ResponseEntity.ok(reservationService.getReservationsByOwner(ownerId));
    }
    
    @GetMapping("/delete/{id}")
    public ResponseEntity deleteReservation(@PathVariable Long id) {
    	reservationService.deleteReservation(id);
    	return ResponseEntity.ok().build();
    }
}