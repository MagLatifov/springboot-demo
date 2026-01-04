package com.example.springbootdemo.controller;

import com.example.springbootdemo.dto.OrderBaseDTO;
import com.example.springbootdemo.service.OrderBaseProducer;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/obase")
public class OrderBaseController {
    private final OrderBaseProducer orderBaseProducer;

    public OrderBaseController(OrderBaseProducer orderBaseProducer) {
        this.orderBaseProducer = orderBaseProducer;
    }

    @PostMapping("/send")
    public ResponseEntity<String> send(@Valid @RequestBody OrderBaseDTO dto) {
        orderBaseProducer.sendOrder(dto);
        return ResponseEntity.ok("Order sent to Kafka successfully");
    }
}
