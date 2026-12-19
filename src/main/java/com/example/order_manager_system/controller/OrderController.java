package com.example.order_manager_system.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_manager_system.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.example.order_manager_system.exception.OrderNotFoundException;
import com.example.order_manager_system.entity.CustomerOrder;

@RestController
@RequiredArgsConstructor // tạo constructor cho các field final hoặc @NonNull
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<CustomerOrder> getAllOrder(
        @RequestParam(required = false) String paymentMethod
    ){
        return orderService.getOrder(paymentMethod);
    }

    @GetMapping("/search")
    public Page<CustomerOrder> searchOrder(
        @RequestParam(defaultValue = "0") Integer pageNumber,
        @RequestParam(defaultValue = "25") Integer pageSize,
        @RequestParam(required = false) String productName,
        @RequestParam(required = false) String paymentMethod
    ){
        return orderService.searchOrder(
            pageNumber,
            pageSize,
            productName, 
            paymentMethod);
    }

    @GetMapping("/{id}")
    public CustomerOrder getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id)
            .orElseThrow(() -> 
                new OrderNotFoundException("Không tìm thấy đơn hàng " + id
            ));
    }

    @PostMapping
    public ResponseEntity<CustomerOrder> addOrder(@Valid @RequestBody CustomerOrder order){
        CustomerOrder savOrder = orderService.addOrder(order);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", "/api/orders/" + savOrder.getId());

        return new ResponseEntity<>(savOrder, headers, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public CustomerOrder editOrder(
            @PathVariable Long id, 
            @RequestBody CustomerOrder editOrder){

            return orderService.editOrder(id, editOrder)
                .orElseThrow(() -> 
                    new OrderNotFoundException("Không tìm thấy đơn hàng " + id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        Boolean deleteOrder = orderService.deleteById(id);
        if(!deleteOrder){
            throw new OrderNotFoundException("Không tìm thấy đơn hàng " + id);
        }  
        return ResponseEntity.noContent().build();   
    }

    
    
}
