package com.example.order_manager_system.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Version
    private Integer version;

    @NotBlank(message = "Tên khách hàng phải từ 2 kí tự")
    @Size(min=2, max=50)
    @Column(length=50)
    private String customerName;

    @Email(message = "Email không đúng định dạng")
    @NotBlank(message = "Email không được để trống")
    @Size(max = 255)
    @Column(length = 255)
    private String email;

    @NotBlank(message = "Tên sản phẩm phải từ 2 kí tự")
    @Size(min=2, max=100)
    private String productName;

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String paymentMethod;

    @OneToOne(mappedBy = "customerOrder", cascade = CascadeType.PERSIST) //mappedBy: nghĩa là quan hệ đc khai báo ở phía Entity OrderShipment
    private OrderShipment orderShipment;

    //Heper Method: Lưu dữ liệu ở CustomerOrder sẽ tự lưu ở phía Entity OrderShipment
    //this: đối tượng thực thi methed hiện tại, là đối tượng trước dấu . gọi hàm
    public void setOrderShipment(OrderShipment shipment){
        this.orderShipment = shipment;//gán shipment cho phía Entity CustomerOrder

        if(shipment != null){
            orderShipment.setCustomerOrder(this); //gán ngược lại cho phía Entity OrderShipment bằng cách set
        }
    }

}
