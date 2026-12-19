package com.example.order_manager_system.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.order_manager_system.OrderClient;

@SpringBootTest
public class OrderClientTest {

    @Autowired
    private OrderClient orderClient;
    
    @Test
    public void getOrders(){
        System.out.println(orderClient.getOrders());
    }



}
