package com.example.springbootdemo.controller;

import com.example.springbootdemo.dto.MessageKafka;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/msg")
public class MessageController {

    private final KafkaTemplate<String, MessageKafka> kafkaTemplate;

    public MessageController(KafkaTemplate<String, MessageKafka> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody MessageKafka messageKafka) {
        kafkaTemplate.send("json-topic", messageKafka);
        return "Send message to Kafka";
    }

}
