package com.example.order_manager_system.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

//Khi mà OrderService có @Primary ở MomoPayment rồi thì Bean sẽ mặc định reject class MomoPayment
//Bây h có Class BankOrderService muốn bean dùng class BankPayment mà kh xóa @Primary của Momo thì sẽ dùng Qualifier

@Service
public class BankOrderService {

    private final PaymentService paymentService;

    public BankOrderService(
        @Qualifier("bankPayment")
        PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void pay(Double amount){
        paymentService.pay(amount);
    }
    
}
