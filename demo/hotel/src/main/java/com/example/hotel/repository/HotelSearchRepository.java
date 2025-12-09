package com.example.hotel.repository;

import com.example.hotel.Document.HotelDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelSearchRepository extends ElasticsearchRepository<HotelDocument, Long> {

    List<HotelDocument> findByCityContainingIgnoreCase(String city);
    List<HotelDocument> findByNameContainingIgnoreCase(String name);
}
