package com.oceanview.reservation.entity;

import com.oceanview.reservation.model.RoomType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations", uniqueConstraints = @UniqueConstraint(columnNames = "reservationNumber"))
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String reservationNumber;

    @Column(nullable = false, length = 120)
    private String guestName;

    @Column(nullable = false, length = 200)
    private String address;

    @Column(nullable = false, length = 30)
    private String contactNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoomType roomType;

    @Column(nullable = false)
    private LocalDate checkInDate;

    @Column(nullable = false)
    private LocalDate checkOutDate;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Reservation() {
        // JPA
    }

    public Reservation(
            String reservationNumber,
            String guestName,
            String address,
            String contactNumber,
            RoomType roomType,
            LocalDate checkInDate,
            LocalDate checkOutDate
    ) {
        this.reservationNumber = reservationNumber;
        this.guestName = guestName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.roomType = roomType;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public String getReservationNumber() { return reservationNumber; }

    public String getGuestName() { return guestName; }

    public String getAddress() { return address; }

    public String getContactNumber() { return contactNumber; }

    public RoomType getRoomType() { return roomType; }

    public LocalDate getCheckInDate() { return checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
