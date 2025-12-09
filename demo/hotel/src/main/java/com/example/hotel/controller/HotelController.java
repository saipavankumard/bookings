package com.example.hotel.controller;

import com.example.hotel.dto.HotelRequest;
import com.example.hotel.dto.HotelResponse;
import com.example.hotel.entity.Hotel;
import com.example.hotel.repository.HotelRepository;
import com.example.hotel.repository.HotelSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/hotels")
@RequiredArgsConstructor
public class HotelController {

    @Autowired
    private HotelRepository repo;

    @Autowired
    private HotelSearchRepository searchRepo;

    @PostMapping("/add")
    public HotelResponse addHotel(@RequestBody HotelRequest req) {

        Hotel hotel = Hotel.builder()
                .name(req.getName())
                .city(req.getCity())
                .availableRooms(req.getAvailableRooms())
                .pricePerNight(req.getPricePerNight())
                .build();

        repo.save(hotel);

        return new HotelResponse(
                hotel.getId(), hotel.getName(), hotel.getCity(),
                hotel.getAvailableRooms(), hotel.getPricePerNight()
        );
    }

    @GetMapping
    public List<Hotel> getAll() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public Object search(@RequestParam String city) {
        try {
            // First try ES
            var results = searchRepo.findByCityContainingIgnoreCase(city);
            if (!results.isEmpty()) return results;

            // fallback to DB
            return repo.findByCityContainingIgnoreCase(city);

        } catch (Exception e) {
            // fallback to DB if ES down
            return repo.findByCityContainingIgnoreCase(city);
        }
    }

    @GetMapping("/{id}")
    public Hotel getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

}
