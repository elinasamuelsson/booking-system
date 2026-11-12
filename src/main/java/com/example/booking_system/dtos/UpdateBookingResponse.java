package com.example.booking_system.dtos;

import org.springframework.http.HttpStatus;

public record UpdateBookingResponse(
        HttpStatus status,
        String instance) {

}
