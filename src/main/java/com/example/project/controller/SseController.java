package com.example.project.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/sse")
public class SseController {

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamStockUpdates() {
        return Flux.interval(Duration.ofSeconds(2))
                .map(sequence -> "Stock Update at " + LocalTime.now() + " : Sabhi books ki sufficient copies mojood hain! (Count: " + sequence + ")");
    }
}