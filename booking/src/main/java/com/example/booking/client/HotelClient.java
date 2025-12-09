package com.example.booking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "hotel-service")
public interface HotelClient {

    @GetMapping("/api/hotels/{id}")
    Object getHotelById(@PathVariable Long id);
}

//@FeignClient(name = "hotel-service", url = "http://localhost:8081")
//public interface HotelClient {
//    @GetMapping("/")
//}
