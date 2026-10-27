package com.example.booking_system.dtos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateBookingRequest(
        @NotBlank(message = "Name is required.")
        @Size(max = 200, message = "Name must be no longer than 200 characters.")
        String name,
        @NotBlank(message = "Email is required.")
        @Email(message = "Email must be a valid email address.")
        String email,
        @NotNull(message = "Date is required.")
        @FutureOrPresent(message = "Date must not be in the past.")
        LocalDate date, // also check if valid date format
        @NotNull(message = "Start time is required.")
        LocalTime startTime, // also check if valid time format
        @NotNull(message = "End time is required.")
        LocalTime endTime, // also check if valid time format
        @Min(value = 1, message = "At least 1 participant is required.")
        @Max(value = 10, message = "No more than 10 participants are allowed.")
        int noOfParticipants
) {}