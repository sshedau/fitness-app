package org.example.aiservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendations/hello")
public class HelloController {
    @GetMapping
    public String greet() {
        return "Hello from RECOMMENDATION-SERVICE" ;
    }
}
