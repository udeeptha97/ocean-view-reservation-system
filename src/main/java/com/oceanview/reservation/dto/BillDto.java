package com.oceanview.reservation.dto;

import com.oceanview.reservation.model.RoomType;

import java.time.LocalDate;

public class BillDto {
    private final String reservationNumber;
    private final String guestName;
    private final RoomType roomType;
    private final LocalDate checkInDate;
    private final LocalDate checkOutDate;
    private final long nights;
    private final int ratePerNight;
    private final long total;

    public BillDto(String reservationNumber, String guestName, RoomType roomType,
                   LocalDate checkInDate, LocalDate checkOutDate,
                   long nights, int ratePerNight, long total) {
        this.reservationNumber = reservationNumber;
        this.guestName = guestName;
        this.roomType = roomType;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.nights = nights;
        this.ratePerNight = ratePerNight;
        this.total = total;
    }

    public String getReservationNumber() { return reservationNumber; }
    public String getGuestName() { return guestName; }
    public RoomType getRoomType() { return roomType; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public long getNights() { return nights; }
    public int getRatePerNight() { return ratePerNight; }
    public long getTotal() { return total; }
}
