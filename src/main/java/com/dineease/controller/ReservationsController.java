package com.dineease.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dineease.dto.ReserveDto;
import com.dineease.service.ReservationsService;

@RestController
@RequestMapping("/reserve")
@CrossOrigin("*")
public class ReservationsController {
	
	@Autowired
	ReservationsService resService;
	
	@PostMapping
	public ResponseEntity reserveBooking(@RequestBody ReserveDto reserve) {
		
		
		Long reservationId=resService.createReservation(reserve);
		return new ResponseEntity(reservationId,HttpStatus.OK);
		
	}

}
