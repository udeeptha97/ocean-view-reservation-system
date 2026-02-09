package com.oceanview.reservation.api;

import com.oceanview.reservation.dto.BillDto;
import com.oceanview.reservation.dto.ReservationForm;
import com.oceanview.reservation.entity.Reservation;
import com.oceanview.reservation.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Simple REST endpoints (web services) to demonstrate a service layer.
 * You can test with Postman or curl.
 */
@RestController
@RequestMapping("/api/reservations")
public class ReservationApiController {

    private final ReservationService reservationService;

    public ReservationApiController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@Valid @RequestBody ReservationForm form) {
        Reservation saved = reservationService.createReservation(form);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{reservationNumber}")
    public ResponseEntity<Reservation> get(@PathVariable String reservationNumber) {
        return ResponseEntity.ok(reservationService.getByReservationNumber(reservationNumber));
    }

    @GetMapping("/{reservationNumber}/bill")
    public ResponseEntity<BillDto> bill(@PathVariable String reservationNumber) {
        return ResponseEntity.ok(reservationService.calculateBill(reservationNumber));
    }
}
