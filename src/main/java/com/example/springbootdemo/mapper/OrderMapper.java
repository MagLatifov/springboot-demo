package com.example.springbootdemo.mapper;

import com.example.springbootdemo.dto.OrderDTO;
import com.example.springbootdemo.model.Customer;
import com.example.springbootdemo.model.Order;

public class OrderMapper {

    public static OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setTotal(order.getTotal());
        dto.setClientName(order.getCustomer().getName());
        return dto;
    }

    public static Order toEntity(OrderDTO dto) {
        Order order = new Order();

        order.setId(dto.getId());
        order.setTotal(dto.getTotal());

        //create object Customer
        Customer customer = new Customer();
        customer.setName(dto.getClientName());
        order.setCustomer(customer);

        return order;

    }
}
