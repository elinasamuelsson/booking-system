package com.example.booking_system.dtos;

import org.springframework.http.HttpStatus;

public record CreateBookingResponse(
        HttpStatus status,
        String instance) {
}