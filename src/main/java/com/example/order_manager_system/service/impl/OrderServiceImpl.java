package com.example.order_manager_system.service.impl;

// import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.order_manager_system.entity.CustomerOrder;
import com.example.order_manager_system.repository.OrderRepository;
import com.example.order_manager_system.service.OrderService;
import com.example.order_manager_system.service.PaymentService;
import com.example.order_manager_system.utils.PaginationUtils;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    // private final ArrayList<CustomerOrder> orders = new ArrayList<>();
    //lấy các PaymentService ra làm
    private final PaymentService paymentService;

    private final OrderRepository orderRepository;

    
    public void pay(Double amount){
        paymentService.pay(amount);
    }

    //Thêm Order
    public CustomerOrder addOrder(CustomerOrder order){ //order này là object và controller gửi xuống
        CustomerOrder savedOrder = CustomerOrder.builder()
            .customerName(order.getCustomerName()) //lấy Name từ order ra
            .email(order.getEmail())
            .productName(order.getProductName())
            .amount(order.getAmount())
            .paymentMethod(order.getPaymentMethod())
            .build();
        return orderRepository.save(savedOrder);
    }

    //Lấy order theo query parameters, nếu kh có thì lấy toàn bộ danh sách
    public List<CustomerOrder> getOrder(String paymentMethod){
        if(paymentMethod == null || paymentMethod.isBlank()){
            return orderRepository.findAll();
        }
        return orderRepository.findByPaymentMethod(paymentMethod);
    }

    //nếu kh tìm tháy productName thì trả về danh sách rỗng
    public Page<CustomerOrder> searchOrder(
        Integer pageNumber,
        Integer pageSize,
        String productName, 
        String paymentMethod){

        Pageable pageable = PaginationUtils.buildPageRequest(pageNumber, pageSize);//tạo đối tượng yêu cầu số trang và số bản ghi mỗi trang

        return orderRepository.findAllByProductNameContainingIgnoreCaseAndPaymentMethod(
            productName, 
            paymentMethod,
            pageable
        );
    }



    //Lấy order theo id
    public Optional<CustomerOrder> getOrderById(Long id){
        return orderRepository.findById(id); //trả về Optional
    }

    //Sửa order
    public Optional<CustomerOrder> editOrder(Long id, CustomerOrder editOrder){
        //Lấy đối tượng có id cần sửa
        Optional<CustomerOrder> checkIdOrder = orderRepository.findById(id);
        
            if(checkIdOrder.isPresent()){
                CustomerOrder edited = checkIdOrder.get(); //lấy đơn hàng hiện tại ra
                    edited.setCustomerName(editOrder.getCustomerName()); //lấy Name từ order ra
                    edited.setEmail(editOrder.getEmail());
                    edited.setProductName(editOrder.getProductName());
                    edited.setAmount(editOrder.getAmount());
                    edited.setPaymentMethod(editOrder.getPaymentMethod());

                return Optional.of(orderRepository.save(edited));
            }
        return Optional.empty();  
    }

    public boolean deleteById(Long id){
        if(orderRepository.existsById(id)){
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
} 
