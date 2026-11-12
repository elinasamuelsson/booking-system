package com.example.booking_system.dtos;

import java.util.List;

import com.example.booking_system.models.Booking;

public record GetAllBookingsResponse(
        List<Booking> bookings,
        String instance) {
}