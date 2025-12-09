package com.example.booking.PostConPreDis;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class BookingLifeCyclemanagement {

    @PostConstruct
    public void init(){
        System.out.println("Dependency Injection Done here....");
    }
}
