package com.example.booking_system.dtos;

import com.example.booking_system.models.Booking;

public record GetBookingByIdResponse(
        Booking booking,
        String instance) {
}
