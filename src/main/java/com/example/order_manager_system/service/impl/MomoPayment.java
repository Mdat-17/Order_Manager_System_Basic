package com.example.order_manager_system.service.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.example.order_manager_system.service.PaymentService;

@Service("momoPayment")
@Primary
public class MomoPayment implements PaymentService {
    @Override
    public void  pay(Double amout){
        System.out.println("Momo Payment: " + amout);
    }
}
