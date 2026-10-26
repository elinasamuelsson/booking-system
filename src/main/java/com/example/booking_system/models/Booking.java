package com.example.booking_system.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Time;
import java.util.Date;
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
    private Date date;

    @Column (name = "start_time")
    private Time startTime;

    @Column (name = "end_time")
    private Time endTime;

    @Column (name = "no_of_participants")
    private int noOfParticipants;

    @Column (name = "status")
    private BookingStatus status;
}
