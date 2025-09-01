package com.dineease.service;

import java.util.List;

import com.dineease.dto.ReservationsDetailsProjection;
import com.dineease.dto.ReserveDto;

public interface ReservationsService {
	
	public Long createReservation(ReserveDto dto);
	
	public List<ReservationsDetailsProjection> getReservationsByOwner(Long ownerId);
	
	public void deleteReservation(Long id);

}
