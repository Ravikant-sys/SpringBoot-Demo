package com.example.demo.controller;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClockController {

    private static final DateTimeFormatter TIME_FORMATTER =
        DateTimeFormatter.ofPattern("HH:mm:ss");

    @GetMapping("/current-time")
    public String getCurrentTime() {
        return LocalTime.now().format(TIME_FORMATTER);
    }
}
