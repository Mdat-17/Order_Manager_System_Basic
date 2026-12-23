package com.example.order_manager_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.order_manager_system.entity.CustomerOrder;
import com.example.order_manager_system.service.BankOrderService;
import com.example.order_manager_system.service.EmailService;
import com.example.order_manager_system.service.OrderService;
// import com.example.order_manager_system.service.impl.CashPayment;
// import com.example.order_manager_system.service.impl.OrderServiceImpl;

@SpringBootApplication
public class OrderManagerSystemApplication {

	public static void main(String[] args) {
		System.out.println("Truoc khi Spring boot khoi dong");
		var context = SpringApplication.run(
			OrderManagerSystemApplication.class, args
		);		

		System.out.println("Sau khi Spring boot chay xong!!!");

		CustomerOrder ct1 = CustomerOrder.builder()
			.id(1L)
			.customerName("Minh Dat")
			.productName("Evita")
			.amount(3000000.0)
			.paymentMethod("Card")
			.build(); //nhớ .build() ở cuối

		System.out.println(ct1);

		//cách tự tạo đối tuongej học ở trường
		// OrderService orderService2 = new OrderServiceImpl(new CashPayment());
		// orderService2.pay(999999.0);

		// Cách dùng Bean để lấy đối tượng @Primary
		OrderService orderService = context.getBean(OrderService.class);
		orderService.pay(123456.0);
		//orderService.addOrder(ct1);
		//orderService.getOrder();

		//Dùng một Service khác để bean lấy từ @Quantifier
		BankOrderService bankOrderService = context.getBean(BankOrderService.class);
		bankOrderService.pay(555555.0);
		

		// OrderController orderController = new OrderController(orderService);
		// orderController.getAllOrder();

		// var emailService = context.getBean(EmailService.class);
		// emailService.sendEmail(
		// 	"mdat93972@gmail.com", 
		// 	"Test gửi Email", 
		// 	"Hello, Tôi đang test gửi email nè kkk !!!!!!");

		// System.out.println("Email da gui!!!");



	}

}
