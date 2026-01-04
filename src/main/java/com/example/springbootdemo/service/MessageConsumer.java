package com.example.springbootdemo.service;

import com.example.springbootdemo.dto.MessageKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @KafkaListener(topics = "json-topic", groupId = "group_id")
    public void consume(MessageKafka message) {
        System.out.println(message.toString());
    }

}
