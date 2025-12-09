package com.example.demo.ExternalService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    private final ExternalService externalService;

    public TestController(ExternalService externalService){
        this.externalService = externalService;
    }

    @GetMapping
    public String testCall() {
        return externalService.callExternalAPI();
    }
}
