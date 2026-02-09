package com.oceanview.reservation.repository;

import com.oceanview.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    Optional<Reservation> findByReservationNumber(String reservationNumber);
    boolean existsByReservationNumber(String reservationNumber);
}
