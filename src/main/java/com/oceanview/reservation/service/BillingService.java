package com.oceanview.reservation.service;

import com.oceanview.reservation.dto.BillDto;
import com.oceanview.reservation.entity.Reservation;
import com.oceanview.reservation.exception.BadRequestException;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;

@Service
public class BillingService {

    public BillDto calculateBill(Reservation reservation) {
        long nights = ChronoUnit.DAYS.between(reservation.getCheckInDate(), reservation.getCheckOutDate());
        if (nights <= 0) {
            throw new BadRequestException("Check-out date must be after check-in date.");
        }

        int ratePerNight = reservation.getRoomType().getNightlyRate();
        long total = nights * (long) ratePerNight;

        return new BillDto(
                reservation.getReservationNumber(),
                reservation.getGuestName(),
                reservation.getRoomType(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                nights,
                ratePerNight,
                total
        );
    }
}
