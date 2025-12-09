package com.example.hotel.Document;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.elasticsearch.annotations.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "hotels")
public class HotelDocument {

    @Id
    private Long id;

    private String name;
    private String city;
    private int rooms;
    private double price;

}
