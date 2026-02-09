package com.oceanview.reservation.service;

import com.oceanview.reservation.dto.BillDto;
import com.oceanview.reservation.entity.Reservation;
import com.oceanview.reservation.model.RoomType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BillingServiceTest {

    @Test
    void calculatesBillCorrectly() {
        BillingService billingService = new BillingService();

        Reservation r = new Reservation(
                "R100",
                "Test Guest",
                "Test Address",
                "0770000000",
                RoomType.STANDARD,
                LocalDate.of(2025, 1, 10),
                LocalDate.of(2025, 1, 13)
        );

        BillDto bill = billingService.calculateBill(r);

        assertEquals(3, bill.getNights());
        assertEquals(RoomType.STANDARD.getNightlyRate(), bill.getRatePerNight());
        assertEquals(3L * RoomType.STANDARD.getNightlyRate(), bill.getTotal());
    }
}
