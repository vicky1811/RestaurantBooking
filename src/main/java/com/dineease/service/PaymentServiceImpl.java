package com.dineease.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dineease.dao.PaymentRepo;
import com.dineease.dao.ReservationsRepo;
import com.dineease.dto.PaymentDto;
import com.dineease.entity.Payment;
import com.dineease.entity.Reservations;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private ReservationsRepo reservationsRepo;

    @Override
    public Boolean savePayment(PaymentDto paymentDto) {
        // validate reservation
        Optional<Reservations> reservationOpt = reservationsRepo.findById(paymentDto.getReservationId());
        if (reservationOpt.isEmpty()) {
            return false; // reservation not found
        }

        Reservations reservation = reservationOpt.get(); // managed entity

        // check if payment already exists for this reservation
        Optional<Payment> existingPaymentOpt = paymentRepo.findByReservation(reservation);

        Payment payment;
        if (existingPaymentOpt.isPresent()) {
            // update existing payment
            payment = existingPaymentOpt.get();
        } else {
            // create new payment
            payment = new Payment();
            payment.setReservation(reservation);
        }

        // update common fields
        if (paymentDto.getAmount() != null) {
            payment.setAmount(BigDecimal.valueOf(paymentDto.getAmount()));
        }
        payment.setPaymentMethod(paymentDto.getPaymentMethod());
        payment.setTransactionId(paymentDto.getTransactionId());
        payment.setPaymentStatus(paymentDto.getPaymentStatus());

        paymentRepo.save(payment);
        return true;
    }
}