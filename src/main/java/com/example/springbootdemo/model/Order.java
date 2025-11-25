package com.example.springbootdemo.model;

public class Order {
    private long id;
    private Customer customer;
    private double total;

    public Order() {}

    public Order(long id, Customer customer, double total) {
        this.id = id;
        this.customer = customer;
        this.total = total;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
