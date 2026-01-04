package com.example.springbootdemo.service;

import com.example.springbootdemo.dto.OrderBaseDTO;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderBaseConsumer {

    @KafkaListener(topics = "order-notifications", groupId = "group_id")
    public void consumer(ConsumerRecord<String, OrderBaseDTO> record) {
        OrderBaseDTO orderBaseDTO = record.value();
        System.out.println("Новый заказ: " + orderBaseDTO.orderId()
                + " для " + orderBaseDTO.customerName()
                + ", сумма: " + orderBaseDTO.totalAmount());
    }

}
