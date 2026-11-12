package com.example.booking_system.controllers;

import com.example.booking_system.dtos.CreateBookingRequest;
import com.example.booking_system.dtos.CreateBookingResponse;
import com.example.booking_system.dtos.GetAllBookingsResponse;
import com.example.booking_system.dtos.GetBookingByIdResponse;
import com.example.booking_system.dtos.UpdateBookingRequest;
import com.example.booking_system.dtos.UpdateBookingResponse;
import com.example.booking_system.services.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    @Value("${INSTANCE:unknown}")
    private String instance;

    @PostMapping
    public ResponseEntity<CreateBookingResponse> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        CreateBookingResponse response = bookingService.createBooking(request, instance);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping
    public ResponseEntity<GetAllBookingsResponse> getAllBookings() {
        GetAllBookingsResponse response = bookingService.getAllBookings(instance);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{bookingId}")
    public ResponseEntity<GetBookingByIdResponse> getBookingById(@PathVariable("bookingId") UUID bookingId) {
        GetBookingByIdResponse response = bookingService.getBookingById(bookingId, instance);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{bookingId}")
    public ResponseEntity<UpdateBookingResponse> updateBooking(@PathVariable("bookingId") UUID bookingId,
            @RequestBody UpdateBookingRequest request) {
        UpdateBookingResponse response = bookingService.updateBooking(bookingId, request, instance);
        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("{bookingId}")
    public ResponseEntity<UpdateBookingResponse> deleteBooking(@PathVariable("bookingId") UUID bookingId) {
        UpdateBookingResponse response = bookingService.deleteBooking(bookingId, instance);
        return ResponseEntity.ok().body(response);
    }
}
