package com.oceanview.reservation.service;

import com.oceanview.reservation.dto.BillDto;
import com.oceanview.reservation.dto.ReservationForm;
import com.oceanview.reservation.entity.Reservation;
import com.oceanview.reservation.exception.BadRequestException;
import com.oceanview.reservation.exception.NotFoundException;
import com.oceanview.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BillingService billingService;

    public ReservationService(ReservationRepository reservationRepository, BillingService billingService) {
        this.reservationRepository = reservationRepository;
        this.billingService = billingService;
    }

    @Transactional
    public Reservation createReservation(ReservationForm form) {
        String number = form.getReservationNumber().trim();

        if (reservationRepository.existsByReservationNumber(number)) {
            throw new BadRequestException("Reservation number already exists: " + number);
        }

        Reservation reservation = new Reservation(
                number,
                form.getGuestName().trim(),
                form.getAddress().trim(),
                form.getContactNumber().trim(),
                form.getRoomType(),
                form.getCheckInDate(),
                form.getCheckOutDate()
        );

        return reservationRepository.save(reservation);
    }

    @Transactional(readOnly = true)
    public Reservation getByReservationNumber(String reservationNumber) {
        return reservationRepository.findByReservationNumber(reservationNumber.trim())
                .orElseThrow(() -> new NotFoundException("Reservation not found: " + reservationNumber));
    }

    @Transactional(readOnly = true)
    public BillDto calculateBill(String reservationNumber) {
        Reservation reservation = getByReservationNumber(reservationNumber);
        return billingService.calculateBill(reservation);
    }
}
