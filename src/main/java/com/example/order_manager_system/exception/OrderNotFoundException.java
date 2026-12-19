package com.example.order_manager_system.exception;

//Class nhận lỗi chung
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message){
        super(message);
    }
}
