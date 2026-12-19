package com.example.order_manager_system.service.impl;

import org.springframework.stereotype.Service;

import com.example.order_manager_system.service.PaymentService;

@Service("cashPayment")
public class CashPayment implements PaymentService {

    @Override
    public void pay(Double amount){
        System.out.println("Cash Payment: " + amount);
    }
}
