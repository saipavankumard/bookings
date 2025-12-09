package com.example.booking.controller;

import com.example.booking.client.HotelClient;
import com.example.booking.dto.BookingRequest;
import com.example.booking.dto.BookingResponse;
import com.example.booking.entity.Booking;
import com.example.booking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/booking")
public class BookingController {

    private final BookingRepository repo;
    private final HotelClient hotelClient;

    @PostMapping
    public BookingResponse createBooking(@RequestBody BookingRequest req, Authentication auth) {

        // 1. get username from JWT
        String username = auth.getName();

        // 2. check hotel exists
        hotelClient.getHotelById(req.getHotelId());

        // 3. save booking
        Booking booking = Booking.builder()
                .username(username)
                .hotelId(req.getHotelId())
                .checkIn(req.getCheckIn())
                .checkOut(req.getCheckOut())
                .guests(req.getGuests())
                .build();

        repo.save(booking);

        return new BookingResponse(
                booking.getId(),
                booking.getHotelId(),
                booking.getUsername(),
                booking.getCheckIn(),
                booking.getCheckOut(),
                booking.getGuests()
        );
    }

    @GetMapping("/my")
    public List<Booking> myBookings(Authentication auth) {
        return repo.findByUsername(auth.getName());
    }
}
