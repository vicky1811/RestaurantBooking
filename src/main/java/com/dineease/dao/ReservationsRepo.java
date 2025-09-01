package com.dineease.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.dineease.dto.ReservationsDetailsProjection;
import com.dineease.entity.Reservations;

@Repository
public interface ReservationsRepo extends JpaRepository<Reservations, Long> {
	 @Query(value="""
	 		SELECT 
    res.reservation_id,
    res.reservation_date,
    res.start_time,
    res.end_time,
    res.num_guests,
    res.status AS reservation_status,
    u.user_id AS customer_id,
    u.name    AS customer_name,
    u.email   AS customer_email,
    u.gender AS customer_gender,
    t.table_id,
    t.table_number,
    t.capacity,
    r.restaurant_id,
    r.name    AS restaurant_name,
    p.payment_id,
    p.amount,
    p.payment_method,
    p.transaction_id,
    p.payment_status,
    p.payment_date
FROM restaurants r
JOIN restaurant_tables t 
    ON r.restaurant_id = t.restaurant_id
JOIN reservations res 
    ON t.table_id = res.table_id
JOIN users u 
    ON res.user_id = u.user_id
LEFT JOIN payments p   -- 👈 some reservations may not have payments yet
    ON res.reservation_id = p.reservation_id
WHERE r.owner_id = :ownerId   -- 👈 Backend la pass panna ownerId
ORDER BY res.reservation_date DESC, res.start_time;
	 		""", nativeQuery=true)
	List<ReservationsDetailsProjection> findReservationsWithPaymentByOwner(@Param("ownerId") Long ownerId);
	 
	 
	 @Modifying
 	@Transactional
 	@Query(value = """
 	    UPDATE restaurant_tables
 	    SET status = 'AVAILABLE'
 	    WHERE table_id = (SELECT table_id FROM reservations WHERE reservation_id = :resId)
 	      AND status = 'RESERVED';
 	    DELETE FROM payments WHERE reservation_id = :resId;
 	    DELETE FROM reservations WHERE reservation_id = :resId;
 	    """, nativeQuery = true)
 	void deleteReservation(@Param("resId") Long resId);
}