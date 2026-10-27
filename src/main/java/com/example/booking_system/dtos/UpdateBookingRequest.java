package com.example.booking_system.dtos;

import com.example.booking_system.models.BookingStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

public record UpdateBookingRequest(
        @Size(min = 1, max = 200, message = "Name must be 1-100 characters")
        String name,
        @Email(message = "Email must be a valid email address.")
        String email,
        @FutureOrPresent(message = "Date must not be in the past.")
        LocalDate date, // also check if valid date format
        LocalTime startTime, // also check if valid time format
        LocalTime endTime, // also check if valid time format
        @Min(value = 1, message = "At least 1 participant is required.")
        @Max(value = 10, message = "No more than 10 participants are allowed.")
        Integer noOfParticipants,
        BookingStatus status // also check if valid BookingStatus value
) {}
