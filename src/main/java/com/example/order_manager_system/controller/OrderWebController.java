package com.example.order_manager_system.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.order_manager_system.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.order_manager_system.entity.CustomerOrder;
import com.example.order_manager_system.exception.OrderNotFoundException;

@Controller
@RequiredArgsConstructor 
@RequestMapping("/orders")
public class OrderWebController {
     private final OrderService orderService;

    @GetMapping
    public String getAllOrder(
        @RequestParam(required = false) String paymentMethod,
        Model model
    ){
        model.addAttribute("orders", orderService.getOrder(paymentMethod));
        return "orders/order";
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

    @GetMapping("/detail/{id}")
    public String getOrderById(
        @PathVariable Long id,
        Model model
    ){
    CustomerOrder order = orderService.getOrderById(id)
       .orElseThrow(() -> 
            new OrderNotFoundException("Không tìm thấy đơn hàng "+id));
        model.addAttribute("order", order);

        return "orders/detail-order";
    }

    @GetMapping("/add")
    public String showAddOrderForm(Model model){
        model.addAttribute("order", new CustomerOrder());
        return "orders/add-order";
    }

    @PostMapping("/add")
    public String addOrder(
        @Valid @ModelAttribute CustomerOrder order){
        orderService.addOrder(order);
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String showEditOrderForm(@PathVariable Long id, Model model){
        model.addAttribute("order", orderService.getOrderById(id));
        model.addAttribute("urlEdit", "/orders/edit/" + id);
        return "orders/edit-order";
    }

    @PostMapping("/edit/{id}")
    public String editOrder(
            @PathVariable Long id, 
            @ModelAttribute CustomerOrder editOrder){
                orderService.editOrder(id, editOrder);
            return "redirect:/orders";
    }

    @PostMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id){
        orderService.deleteById(id);
        // if(!deleteOrder){
        //     throw new OrderNotFoundException("Không tìm thấy đơn hàng " + id);
        // }  
         return "redirect:/orders";  
    }


}
