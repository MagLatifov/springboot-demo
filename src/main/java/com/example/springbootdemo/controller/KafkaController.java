package com.example.springbootdemo.controller;

import com.example.springbootdemo.service.KafkaProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducer kafkaProducer;

    public KafkaController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/publish")
    public String sendMessageToKafkaTopic(@RequestParam("message") String message) {
        kafkaProducer.sendMessage(message);
        return "Сообщение отпралено в Kafka";
    }

}
