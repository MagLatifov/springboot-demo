package com.example.springbootdemo.service;

import com.example.springbootdemo.dto.OrderBaseDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderBaseProducer {

    private static final String TOPIC = "order-notifications";
    private final KafkaTemplate<String, OrderBaseDTO> kafkaTemplate;

    public OrderBaseProducer(KafkaTemplate<String, OrderBaseDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderBaseDTO orderBaseDTO) {
        kafkaTemplate.send(TOPIC, orderBaseDTO);
        System.out.println("Sent order to Kafka: " + orderBaseDTO.orderId());
    }

}
