package com.example.springbootdemo.repository;

import com.example.springbootdemo.model.Order;

import java.util.List;

public interface OrderRepository {
    List<Order> findAll();
    Order findById(Long id);
    void save(Order order);
    void deleteById(Long id);
    void update(Order order);
}
