package com.oceanview.reservation.dto;

import com.oceanview.reservation.model.RoomType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ReservationForm {

    @NotBlank(message = "Reservation number is required")
    @Size(max = 30, message = "Reservation number is too long")
    private String reservationNumber;

    @NotBlank(message = "Guest name is required")
    @Size(max = 120, message = "Guest name is too long")
    private String guestName;

    @NotBlank(message = "Address is required")
    @Size(max = 200, message = "Address is too long")
    private String address;

    @NotBlank(message = "Contact number is required")
    @Size(max = 30, message = "Contact number is too long")
    private String contactNumber;

    @NotNull(message = "Room type is required")
    private RoomType roomType;

    @NotNull(message = "Check-in date is required")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date is required")
    private LocalDate checkOutDate;

    @AssertTrue(message = "Check-out date must be after check-in date")
    public boolean isDateRangeValid() {
        if (checkInDate == null || checkOutDate == null) return true; // handled by @NotNull
        return checkOutDate.isAfter(checkInDate);
    }

    public String getReservationNumber() { return reservationNumber; }
    public void setReservationNumber(String reservationNumber) { this.reservationNumber = reservationNumber; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public RoomType getRoomType() { return roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
}
