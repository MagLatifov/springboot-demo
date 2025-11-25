package com.example.springbootdemo.dto;

public class OrderDTO {
    private long id;
    private String clientName;
    private double total;

    public OrderDTO() {}

    public OrderDTO(long id, String clientName, double total) {
        this.id = id;
        this.clientName = clientName;
        this.total = total;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
