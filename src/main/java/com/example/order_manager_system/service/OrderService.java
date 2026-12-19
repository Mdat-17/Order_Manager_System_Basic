package com.example.order_manager_system.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.example.order_manager_system.entity.CustomerOrder;


public interface OrderService {

    void pay(Double amount);
    //Thêm Order
    CustomerOrder addOrder(CustomerOrder order);
    //Lấy tòan bộ Order
    List<CustomerOrder> getOrder(String paymentMethod);

    Optional<CustomerOrder> getOrderById(Long id);

    Optional<CustomerOrder> editOrder(Long id, CustomerOrder order);

    boolean deleteById(Long id);


    //BT: API tìm sp trong tên có chữ Samsung bằng Query Parameters
    Page<CustomerOrder> searchOrder(
            Integer pageNumber,
            Integer pageSize,
            String productName,
            String paymentMethod);
}
