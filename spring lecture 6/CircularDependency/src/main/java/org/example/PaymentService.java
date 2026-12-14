package org.example;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

   private OrderService orderService;

   public PaymentService(OrderService orderService){
       this.orderService = orderService;
   }

   public void pay(){
       System.out.println("paid for order");
//       orderService.listOfItems();  --> we should not handle or call other class methods
   }
}
