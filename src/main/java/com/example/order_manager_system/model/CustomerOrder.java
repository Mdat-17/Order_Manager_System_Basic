package com.example.order_manager_system.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data //Dùng Lombok để đỡ viết các getter, setter cho gọn bớt
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerOrder {
    // @Id //khóa chính
    // @GeneratedValue(strategy = GenerationType.AUTO) //tự tăng
    private Long id; //chỉ dc truy câp ở class Author
    private String customerName;
    private String productName;
    private Double amount;
    private String paymentMethod;

    @Override
    public String toString() {
        return "CustomerOrder{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", productName='" + productName + '\'' +
                ", amount='" + amount + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }

    public void display(){
        System.out.println(
            "ID: " + id +
            " | Customer: " + customerName +
            " | Amount: " + amount +
            " | Payment Method: " + paymentMethod
        );
    }

    

}
