package com.example.order_manager_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderRequest {
    private String customerName;
    private String productName;
    private Double amount;
    private String paymentMethod;
}
