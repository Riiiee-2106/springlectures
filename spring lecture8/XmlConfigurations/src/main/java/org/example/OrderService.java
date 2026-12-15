package org.example;


import org.example.Payment.Payment;
import org.springframework.stereotype.Component;


public class OrderService {

    private Payment paymentService;


//    public OrderService(PaymentService paymentService){
//        this.paymentService = paymentService;
//    }

    public void setPaymentServiceBean(Payment paymentService){
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order placed");
    }
}
