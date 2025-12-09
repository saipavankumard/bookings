package com.example.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HotelResponse {
    private Long id;
    private String name;
    private String city;
    private int availableRooms;
    private double pricePerNight;
}
