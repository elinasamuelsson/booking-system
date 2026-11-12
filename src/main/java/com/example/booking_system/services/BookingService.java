package com.example.booking_system.services;

import com.example.booking_system.dtos.CreateBookingRequest;
import com.example.booking_system.dtos.CreateBookingResponse;
import com.example.booking_system.dtos.GetAllBookingsResponse;
import com.example.booking_system.dtos.GetBookingByIdResponse;
import com.example.booking_system.dtos.UpdateBookingRequest;
import com.example.booking_system.dtos.UpdateBookingResponse;
import com.example.booking_system.models.Booking;
import com.example.booking_system.repositories.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;

    public CreateBookingResponse createBooking(CreateBookingRequest request, String instance) {
        bookingRepository.save(
                new Booking(
                        request.name(),
                        request.email(),
                        request.date(),
                        request.startTime(),
                        request.endTime(),
                        request.noOfParticipants()));

        return new CreateBookingResponse(HttpStatus.CREATED, instance);
    }

    public GetAllBookingsResponse getAllBookings(String instance) {
        return new GetAllBookingsResponse(bookingRepository.findAll(), instance);
    }

    public GetBookingByIdResponse getBookingById(UUID bookingId, String instance) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such booking exists."));
        return new GetBookingByIdResponse(booking, instance);
    }

    public UpdateBookingResponse updateBooking(UUID bookingId, UpdateBookingRequest request, String instance)
            throws ResponseStatusException {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such booking exists."));

        if (request.name() != null)
            booking.setName(request.name());
        if (request.email() != null)
            booking.setEmail(request.email());
        if (request.date() != null)
            booking.setDate(request.date());
        if (request.startTime() != null)
            booking.setStartTime(request.startTime());
        if (request.endTime() != null)
            booking.setEndTime(request.endTime());
        if (request.noOfParticipants() != null)
            booking.setNoOfParticipants(request.noOfParticipants());
        if (request.status() != null)
            booking.setStatus(request.status());

        bookingRepository.save(booking);
        return new UpdateBookingResponse(HttpStatus.ACCEPTED, instance);
    }

    public UpdateBookingResponse deleteBooking(UUID bookingId, String instance) {
        bookingRepository.deleteById(bookingId);
        return new UpdateBookingResponse(HttpStatus.ACCEPTED, instance);
    }
}