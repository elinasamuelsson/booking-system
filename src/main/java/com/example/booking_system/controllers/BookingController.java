package com.example.booking_system.controllers;

import com.example.booking_system.dtos.CreateBookingRequest;
import com.example.booking_system.dtos.UpdateBookingRequest;
import com.example.booking_system.models.Booking;
import com.example.booking_system.services.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<HttpStatus> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        bookingService.createBooking(request);
        return ResponseEntity.ok(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> response = bookingService.getAllBookings();
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{bookingId}")
    public ResponseEntity<Booking> getBookingById(@PathVariable("bookingId") UUID bookingId) {
        Booking response = bookingService.getBookingById(bookingId);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{bookingId}")
    public ResponseEntity<HttpStatus> updateBooking(@PathVariable("bookingId") UUID bookingId, @RequestBody UpdateBookingRequest request) {
        bookingService.updateBooking(bookingId, request);
        return ResponseEntity.ok(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("{bookingId}")
    public ResponseEntity<HttpStatus> deleteBooking(@PathVariable("bookingId") UUID bookingId) {
        bookingService.deleteBooking(bookingId);
        return ResponseEntity.ok(HttpStatus.ACCEPTED);
    }
}
