package com.dineease.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import com.dineease.dao.PaymentRepo;
import com.dineease.dao.ReservationsRepo;
import com.dineease.dto.PaymentDto;
import com.dineease.entity.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


class PaymentServiceImplTest {

    @Mock
    private PaymentRepo paymentRepo;

    @Mock
    private ReservationsRepo reservationsRepo;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private Reservations reservation;
    private PaymentDto paymentDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Dummy Reservation
        reservation = new Reservations();
        reservation.setReservationId(1L);

        // Dummy PaymentDto
        paymentDto = new PaymentDto();
        paymentDto.setReservationId(1L);
        paymentDto.setAmount(2000);
        paymentDto.setPaymentMethod(PaymentMethod.CARD);
        paymentDto.setTransactionId("TXN12345");
        paymentDto.setPaymentStatus(PaymentStatus.SUCCESS);
    }

    @Test
    void testSavePayment_WhenReservationNotFound() {
        when(reservationsRepo.findById(1L)).thenReturn(Optional.empty());

        Boolean result = paymentService.savePayment(paymentDto);

        assertFalse(result, "Should return false if reservation is not found");
        verify(paymentRepo, never()).save(any(Payment.class));
    }

    @Test
    void testSavePayment_WhenNewPaymentCreated() {
        when(reservationsRepo.findById(1L)).thenReturn(Optional.of(reservation));
        when(paymentRepo.findByReservation(reservation)).thenReturn(Optional.empty());

        Boolean result = paymentService.savePayment(paymentDto);

        assertTrue(result, "Should return true when payment is successfully created");
        verify(paymentRepo, times(1)).save(any(Payment.class));
    }

    @Test
    void testSavePayment_WhenExistingPaymentUpdated() {
        Payment existingPayment = new Payment();
        existingPayment.setPaymentId(10L);
        existingPayment.setReservation(reservation);
        existingPayment.setAmount(BigDecimal.valueOf(1000));
        existingPayment.setPaymentStatus(PaymentStatus.PENDING);

        when(reservationsRepo.findById(1L)).thenReturn(Optional.of(reservation));
        when(paymentRepo.findByReservation(reservation)).thenReturn(Optional.of(existingPayment));

        Boolean result = paymentService.savePayment(paymentDto);

        assertTrue(result, "Should return true when payment is updated");
        assertEquals(BigDecimal.valueOf(2000), existingPayment.getAmount(), "Amount should be updated");
        assertEquals(PaymentStatus.SUCCESS, existingPayment.getPaymentStatus(), "Status should be updated");
        verify(paymentRepo, times(1)).save(existingPayment);
    }
}