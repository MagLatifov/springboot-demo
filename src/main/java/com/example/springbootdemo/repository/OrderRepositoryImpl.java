package com.example.springbootdemo.repository;

import com.example.springbootdemo.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public List<Order> findAll() {
        return orders;
    }

    @Override
    public Order findById(Long id) {
        return orders
                .stream()
                .filter(order -> order.getId() == id)
                .findFirst().orElse(null);
    }

    @Override
    public void save(Order order) {
        boolean updated = false;

        // проверяем есть ли такая запись с таким ID,
        // если есть то обновляем
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId() == order.getId()) {
               orders.set(i, order);
               updated = true;
               break;
            }
        }

        //если нету то добавляем
        if (!updated) orders.add(order);
    }

    @Override
    public void deleteById(Long id) {
        orders.removeIf(order -> order.getId() == id);
    }

    @Override
    public void update(Order order) {
        save(order);
    }
}
