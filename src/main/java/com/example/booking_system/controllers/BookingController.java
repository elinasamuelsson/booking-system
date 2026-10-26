package com.example.booking_system.controllers;

import com.example.booking_system.dtos.BookingRequest;
import com.example.booking_system.models.Booking;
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
    private final UserService userService;

    @PostMapping
    public ResponseEntity<HttpStatus> createBooking(@RequestBody BookingRequest request) {
        userService.createBooking(request);
        return ResponseEntity.ok(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> response = userService.getAllBookings();
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{bookingId}")
    public ResponseEntity<Booking> getBooking(@PathVariable("bookingId") UUID bookingId) {
        Booking response = userService.getBookingById(bookingId);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{bookingId}")
    public ResponseEntity<HttpStatus> updateBooking(@PathVariable("bookingId") UUID bookingId, @RequestBody BookingRequest request) {
        userService.updateBooking(bookingId, request);
        return ResponseEntity.ok(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("{bookingId}")
    public ResponseEntity<HttpStatus> deleteBooking(@PathVariable("bookingId") UUID bookingId) {
        userService.deleteBooking(bookingId);
        return ResponseEntity.ok(HttpStatus.ACCEPTED);
    }
}
