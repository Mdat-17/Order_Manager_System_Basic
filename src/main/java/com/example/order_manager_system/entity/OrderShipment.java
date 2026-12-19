package com.example.order_manager_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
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
public class OrderShipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable=false, updatable=false)
    private Long id;

    @Version
    private Integer version;

    @NotBlank(message = "Đơn vị vận chuyển phải hợp lệ")
    @Size(min=2, max=50)
    @Column(length = 50)
    private String shipping_method;

    @OneToOne
    @JoinColumn(name = "customer_order_id") //tạo cột tham chiếu
    private CustomerOrder customerOrder;

}
