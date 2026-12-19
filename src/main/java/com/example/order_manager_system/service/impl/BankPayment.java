package com.example.order_manager_system.service.impl;

import org.springframework.stereotype.Service;

import com.example.order_manager_system.service.PaymentService;

@Service("bankPayment")
public class BankPayment implements PaymentService {
    @Override
    public  void pay(Double amout){
        System.out.println("Bank Payment: " + amout);
    }
}
