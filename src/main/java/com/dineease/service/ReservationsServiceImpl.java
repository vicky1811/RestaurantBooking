package com.dineease.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

@Service
public class ReservationsServiceImpl implements ReservationsService{

    @Autowired
    private ReservationsRepo reservationRepository;

    @Autowired
    private UsersRepo userRepository;

    @Autowired
    private RestaurantTablesRepo tableRepository;
    
    
    
    @Autowired
    private PaymentRepo paymentRepo;
    
    
    
    

    // Create Reservation
    public Long createReservation(ReserveDto dto) {
        Users user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        RestaurantTables table = tableRepository.findById(dto.getTableId())
                .orElseThrow(() -> new TableNotFoundException("Table not found"));

        Reservations reservation = new Reservations();
        reservation.setUser(user);
        reservation.setTable(table);
        reservation.setReservationDate(LocalDate.now());
        DateTimeFormatter format=DateTimeFormatter.ofPattern("HH:mm:ss");
        
        reservation.setStartTime(LocalTime.parse(dto.getStartTime(),format));
        reservation.setEndTime(LocalTime.parse(dto.getEndTime(),format));
        reservation.setNumGuests(dto.getNumOfGuests());
        reservation.setSpecialRequest(dto.getSpecialRequests());
        reservation.setStatus(dto.getStatus() != null ? dto.getStatus() : "BOOKED");

        Reservations saved = reservationRepository.save(reservation);
        table.setStatus("RESERVED");
        tableRepository.save(table);
        
        return saved.getReservationId();
    }
    
    public List<ReservationsDetailsProjection> getReservationsByOwner(Long ownerId) {
        return reservationRepository.findReservationsWithPaymentByOwner(ownerId);
    }
    
    public void deleteReservation(Long id) {
    	
    	Optional<Reservations> opt=reservationRepository.findById(id);
    	Users user=opt.get().getUser();
    	Optional<Payment> opt1 =paymentRepo.findByReservation(opt.get());
    	Payment payment=opt1.get();
    	
    	BigDecimal amount=payment.getAmount();
    	
    	
    	user.setBalance(user.getBalance()+amount.intValue());
    	userRepository.save(user);
    	
    	
    	reservationRepository.deleteReservation(id);
    }

//    // Get All Reservations
//    public List<ReservationDTO> getAllReservations() {
//        return reservationRepository.findAll()
//                .stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());
//    }
//
//    // Get Single Reservation
//    public ReservationDTO getReservationById(Long id) {
//        Reservations reservation = reservationRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Reservation not found"));
//        return mapToDTO(reservation);
//    }

    // Delete Reservation
    
    	
    

//    // Mapping method
//    private ReservationDTO mapToDTO(Reservations res) {
//        ReservationDTO dto = new ReservationDTO();
//        dto.setReservationId(res.getReservationId());
//        dto.setUserId(res.getUser().getUserId());
//        dto.setTableId(res.getTable().getTableId());
//        dto.setReservationDate(res.getReservationDate());
//        dto.setStartTime(res.getStartTime());
//        dto.setEndTime(res.getEndTime());
//        dto.setNumGuests(res.getNumGuests());
//        dto.setSpecialRequest(res.getSpecialRequest());
//        dto.setStatus(res.getStatus());
//        return dto;
//    }
}