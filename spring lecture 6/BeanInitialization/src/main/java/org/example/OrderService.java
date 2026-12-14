package org.example;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {


    PaymentService paymentService;
    public OrderService(@Lazy PaymentService paymentService){ //as ps is lazy - we add proxy of ps to os

//        System.out.println("order service created");
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("order placed");
    }

    public void getOrderDetails(){
        System.out.println("order details");
    }
}
