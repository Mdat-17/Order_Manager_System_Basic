package com.example.order_manager_system.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order_manager_system.entity.CustomerOrder;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long>{
    List<CustomerOrder> findByPaymentMethod(String paymentMethod);

    Page<CustomerOrder> findAllByProductNameContainingIgnoreCaseAndPaymentMethod(
        String productName, 
        String paymentMethod,
        Pageable pageable
    );
}

