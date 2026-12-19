package com.example.order_manager_system;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;



@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder){
        this.restClient = builder.build();
    }

    public String getOrders(){
        return restClient
            .get()
            .uri("/api/orders")
            .retrieve() // thực hiện lấy response
            .body(String.class); //đọc response body thàng String
    }

    


}
