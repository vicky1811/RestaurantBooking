package com.dineease.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dineease.entity.Payment;
import com.dineease.entity.Reservations;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long>{

	Optional<Payment> findByReservation(Reservations reservation);

}
