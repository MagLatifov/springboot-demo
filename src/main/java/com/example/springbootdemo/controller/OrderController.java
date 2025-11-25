package com.example.springbootdemo.controller;

import com.example.springbootdemo.dto.OrderDTO;
import com.example.springbootdemo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // Выведем все заказы
    @GetMapping
    public List<OrderDTO> getAll() {
        return service.getAll();
    }

    //Добавить заказ
    @PostMapping
    public void create(@RequestBody OrderDTO dto) {
        service.add(dto);
    }

    //получить по запись по Id
    @GetMapping("/{id}")
    public OrderDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    //Обновить запись
    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody OrderDTO dto) {
        service.update(id, dto);
    }

    //Удаление записи
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
