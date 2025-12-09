package com.example.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookingResponse {
    private Long id;
    private Long hotelId;
    private String username;
    private String checkIn;
    private String checkOut;
    private int guests;
}
