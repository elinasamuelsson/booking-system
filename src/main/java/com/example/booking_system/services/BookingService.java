package com.example.booking_system.services;

import com.example.booking_system.dtos.CreateBookingRequest;
import com.example.booking_system.dtos.UpdateBookingRequest;
import com.example.booking_system.models.Booking;
import com.example.booking_system.repositories.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;

    public void createBooking(CreateBookingRequest request) {
        bookingRepository.save(
                new Booking(
                        request.name(),
                        request.email(),
                        request.date(),
                        request.startTime(),
                        request.endTime(),
                        request.noOfParticipants()
                )
        );
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(UUID bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such booking exists."));
    }

    public void updateBooking(UUID bookingId, UpdateBookingRequest request) throws ResponseStatusException {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such booking exists."));

        if (request.name() != null) booking.setName(request.name());
        if (request.email() != null) booking.setEmail(request.email());
        if (request.date() != null) booking.setDate(request.date());
        if (request.startTime() != null) booking.setStartTime(request.startTime());
        if (request.endTime() != null) booking.setEndTime(request.endTime());
        if (request.noOfParticipants() != null) booking.setNoOfParticipants(request.noOfParticipants());
        if (request.status() != null) booking.setStatus(request.status());

        bookingRepository.save(booking);
    }

    public void deleteBooking(UUID bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}