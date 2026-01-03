package com.example.springbootdemo.service;

import com.example.springbootdemo.dto.OrderDTO;
import com.example.springbootdemo.mapper.OrderMapper;
import com.example.springbootdemo.model.*;
import com.example.springbootdemo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<OrderDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(OrderMapper::toDTO)
                .toList();
    }

    public OrderDTO getById(Long id) {
        Order order = repository.findById(id);
        return order != null ? OrderMapper.toDTO(order) : null;
    }

    public void add(OrderDTO dto) {
        repository.save(OrderMapper.toEntity(dto));
    }

    public boolean update(Long id, OrderDTO dto) {
        Order order = repository.findById(id);
        if (order == null) return false;

        Order updated = OrderMapper.toEntity(dto);
        updated.setId(id);
        repository.save(updated);
        return true;
    }

    public boolean delete(Long id) {
        Order order = repository.findById(id);
        if (order == null) return false;
        repository.deleteById(id);
        return true;
    }

}
