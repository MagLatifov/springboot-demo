package com.example.springbootdemo.dto;

import jakarta.validation.constraints.NotNull;

public record OrderBaseDTO(
    Long orderId,

    @NotNull(message = "Имя покупателя не должно быть пустым")
    String customerName,

    Double totalAmount
) {
}
