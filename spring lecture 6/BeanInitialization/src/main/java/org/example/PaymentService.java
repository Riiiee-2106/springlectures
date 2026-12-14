package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component
public class PaymentService {

    private OrderService orderService ;

    public PaymentService (OrderService orderService){
//        System.out.println("payment service created");
        this.orderService = orderService;
    }

    void pay(){
        System.out.println("payment done!");
        orderService.getOrderDetails();
    }


}
