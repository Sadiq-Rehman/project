package com.example.project.controller;

import com.example.project.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @GetMapping("/publish")
    public String publishMessage(@RequestParam("message") String message) {
        // Service ko call karke Kafka mein message bhejen
        kafkaProducerService.sendMessage(message);

        // Browser par plain text dikhane ke liye
        return "Message successfully sent to Kafka: " + message;
    }
}