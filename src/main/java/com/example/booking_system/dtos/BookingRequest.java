package com.example.booking_system.dtos;

import com.example.booking_system.models.BookingStatus;

import java.sql.Time;
import java.util.Date;

public record BookingRequest(
        String name,
        String email,
        Date date,
        Time startTime,
        Time endTime,
        int noOfParticipants,
        BookingStatus status
) {
}
