package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    private PaymentService paymentService;
//    generally if orderservice dependence on payment , how it gets resolved because it is private?without contructor and setter injection
//    it happens as --> spring create bean defn - uses reflection to do dependency


//    private  OrderService(PaymentService paymentService){
//        this.paymentService = paymentService ;
//    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("order placed");
        listOfItems(); //orderservice should call its method
    }

    public void listOfItems(){
        System.out.println("list of ordered items");
    }
}
