package com.example.hotel.Service;

import com.example.hotel.Document.HotelDocument;
import com.example.hotel.repository.HotelRepository;
import com.example.hotel.repository.HotelSearchRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HotelSearchSyncService {

    private final HotelRepository hotelRepo;
    private final HotelSearchRepository searchRepo;

    @PostConstruct
    public void syncHotelsToES() {
        System.out.println("📡 Syncing Hotels DB → Elasticsearch...");

        var hotels = hotelRepo.findAll();

        hotels.forEach(h -> {
            HotelDocument doc = HotelDocument.builder()
                    .id(h.getId())
                    .name(h.getName())
                    .city(h.getCity())
                    .build();
            searchRepo.save(doc);
        });

        System.out.println("✅ Sync Complete!");
    }
}
