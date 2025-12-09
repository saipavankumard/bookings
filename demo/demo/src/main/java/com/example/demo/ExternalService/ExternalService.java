package com.example.demo.ExternalService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalService {
    private final RestTemplate restTemplate;

    public ExternalService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "myService", fallbackMethod = "fallback")
    public String callExternalAPI(){
        return restTemplate.getForObject("http://localhost:8081/dummy", String.class);

    }

    public String fallback(Exception ex) {
        return "External service unavailable. Fallback executed.";
    }
}
