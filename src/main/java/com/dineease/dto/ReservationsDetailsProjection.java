package com.dineease.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public interface ReservationsDetailsProjection {
    Long getReservationId();
    LocalDate getReservationDate();
    LocalTime getStartTime();
    LocalTime getEndTime();
    Integer getNumGuests();
    String getReservationStatus();
    Long getCustomerId();
    String getCustomerName();
    String getCustomerEmail();
    String getCustomerGender();
    Long getTableId();
    String getTableNumber();
    Integer getCapacity();
    Long getRestaurantId();
    String getRestaurantName();
    Long getPaymentId();
    BigDecimal getAmount();
    String getPaymentMethod();
    String getTransactionId();
    String getPaymentStatus();
    java.sql.Timestamp getPaymentDate(); // or LocalDateTime if Hibernate converts
}