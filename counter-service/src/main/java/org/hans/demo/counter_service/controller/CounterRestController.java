package org.hans.demo.counter_service.controller;

import org.hans.demo.counter_service.service.CounterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/counter")
public class CounterRestController {

    private final CounterService counterService;

    public CounterRestController(CounterService counterService) {
        this.counterService = counterService;
    }

    @PostMapping("/")
    ResponseEntity<?> counter () {
        counterService.counter();
        return ResponseEntity.noContent().build();
    }
}
