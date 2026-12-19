package com.example.order_manager_system.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.order_manager_system.entity.CustomerOrder;

import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("local-mysql")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CustomerOrderLockTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    @Transactional
    void testDBLock(){
        CustomerOrder customerOrder = orderRepository.findById(1L).orElseThrow();

        customerOrder.setAmount(49999.0);
        orderRepository.saveAndFlush(customerOrder);
    }
}
