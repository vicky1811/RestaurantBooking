package com.dineease.service;

import com.dineease.dao.PaymentRepo;
import com.dineease.dao.ReservationsRepo;
import com.dineease.dao.RestaurantTablesRepo;
import com.dineease.dao.UsersRepo;
import com.dineease.dto.ReservationsDetailsProjection;
import com.dineease.dto.ReserveDto;
import com.dineease.entity.Payment;
import com.dineease.entity.Reservations;
import com.dineease.entity.RestaurantTables;
import com.dineease.entity.Users;
import com.dineease.exceptions.TableNotFoundException;
import com.dineease.exceptions.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservationsServiceImplTest {

    @Mock
    private ReservationsRepo reservationsRepo;

    @Mock
    private UsersRepo usersRepo;

    @Mock
    private RestaurantTablesRepo tablesRepo;

    @Mock
    private PaymentRepo paymentRepo;

    @InjectMocks
    private ReservationsServiceImpl reservationsService;

    private Users user;
    private RestaurantTables table;
    private Reservations reservation;
    private Payment payment;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new Users();
        user.setUserId(1L);
        user.setName("John");
        user.setBalance(100);

        table = new RestaurantTables();
        table.setTableId(10L);
        table.setStatus("AVAILABLE");

        reservation = new Reservations();
        reservation.setReservationId(100L);
        reservation.setUser(user);
        reservation.setTable(table);
        reservation.setReservationDate(LocalDate.now());
        reservation.setStartTime(LocalTime.of(12, 0));
        reservation.setEndTime(LocalTime.of(14, 0));
        reservation.setNumGuests(4);
        reservation.setStatus("BOOKED");

        payment = new Payment();
        payment.setPaymentId(200L);
        payment.setAmount(BigDecimal.valueOf(50));
        payment.setReservation(reservation);
    }

    @Test
    void testCreateReservation_Success() {
        ReserveDto dto = new ReserveDto();
        dto.setUserId(1L);
        dto.setTableId(10L);
        dto.setStartTime("12:00:00");
        dto.setEndTime("14:00:00");
        dto.setNumOfGuests(4);
        dto.setSpecialRequests("Near window");

        when(usersRepo.findById(1L)).thenReturn(Optional.of(user));
        when(tablesRepo.findById(10L)).thenReturn(Optional.of(table));
        when(reservationsRepo.save(any(Reservations.class))).thenAnswer(i -> {
            Reservations r = i.getArgument(0);
            r.setReservationId(100L);
            return r;
        });
        when(tablesRepo.save(any(RestaurantTables.class))).thenReturn(table);

        Long id = reservationsService.createReservation(dto);

        assertNotNull(id);
        assertEquals(100L, id);
        assertEquals("RESERVED", table.getStatus());

        verify(usersRepo, times(1)).findById(1L);
        verify(tablesRepo, times(1)).findById(10L);
        verify(reservationsRepo, times(1)).save(any(Reservations.class));
        verify(tablesRepo, times(1)).save(any(RestaurantTables.class));
    }

    @Test
    void testCreateReservation_UserNotFound() {
        ReserveDto dto = new ReserveDto();
        dto.setUserId(999L);
        dto.setTableId(10L);

        when(usersRepo.findById(999L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> reservationsService.createReservation(dto));
    }

    @Test
    void testCreateReservation_TableNotFound() {
        ReserveDto dto = new ReserveDto();
        dto.setUserId(1L);
        dto.setTableId(999L);

        when(usersRepo.findById(1L)).thenReturn(Optional.of(user));
        when(tablesRepo.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TableNotFoundException.class, () -> reservationsService.createReservation(dto));
    }

    @Test
    void testGetReservationsByOwner() {
        ReservationsDetailsProjection projection = mock(ReservationsDetailsProjection.class);
        when(reservationsRepo.findReservationsWithPaymentByOwner(5L)).thenReturn(List.of(projection));

        List<ReservationsDetailsProjection> result = reservationsService.getReservationsByOwner(5L);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(reservationsRepo, times(1)).findReservationsWithPaymentByOwner(5L);
    }

    @Test
    void testDeleteReservation() {
        when(reservationsRepo.findById(100L)).thenReturn(Optional.of(reservation));
        when(paymentRepo.findByReservation(reservation)).thenReturn(Optional.of(payment));
        when(usersRepo.save(any(Users.class))).thenReturn(user);

        reservationsService.deleteReservation(100L);

        assertEquals(150, user.getBalance()); // balance updated
        verify(usersRepo, times(1)).save(user);
        verify(reservationsRepo, times(1)).deleteReservation(100L);
    }

    @Test
    void testDeleteReservation_NoPayment() {
        when(reservationsRepo.findById(100L)).thenReturn(Optional.of(reservation));
        when(paymentRepo.findByReservation(reservation)).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> reservationsService.deleteReservation(100L));
    }
}