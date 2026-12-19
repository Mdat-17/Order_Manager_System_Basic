package com.example.order_manager_system;

import org.springframework.web.client.RestClient;

public class OrderClientTest {

    public static void main(String[] args) {

        RestClient.Builder builder = RestClient.builder()
            .baseUrl("http://localhost:8080");
            
        OrderClient orderClient = new OrderClient(builder);

        String ketqua =  orderClient.getOrders();

        System.out.println("Ket qua goi API GET Order:" + ketqua);
    }
}
