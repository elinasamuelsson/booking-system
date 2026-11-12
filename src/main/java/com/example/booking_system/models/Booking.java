package com.example.booking_system.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "booking_id")
    private UUID bookingId;

    @Column(name = "name")
    private String name;

    @Column (name = "email")
    private String email;

    @Column (name = "date")
    private LocalDate date;

    @Column (name = "start_time")
    private LocalTime startTime;

    @Column (name = "end_time")
    private LocalTime endTime;

    @Column (name = "no_of_participants")
    private int noOfParticipants;

    @Enumerated(EnumType.STRING)
    @Column (name = "status")
    private BookingStatus status;

    public Booking(String name, String email,  LocalDate date, LocalTime startTime, LocalTime endTime, int noOfParticipants) {
        this.name = name;
        this.email = email;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.noOfParticipants = noOfParticipants;
        this.status = BookingStatus.PENDING;
    }
}
