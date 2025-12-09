package com.example.hotel.dto;

import lombok.Data;

@Data
public class HotelRequest {
    private String name;
    private String city;
    private int availableRooms;
    private double pricePerNight;
}
