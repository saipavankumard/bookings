package com.example.booking.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private Long hotelId;
    private String checkIn;
    private String checkOut;
    private int guests;
}
