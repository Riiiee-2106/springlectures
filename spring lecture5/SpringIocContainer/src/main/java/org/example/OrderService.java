package org.example;

import org.example.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component  //annotation which tells to make object of these classes
public class OrderService {




//    private PaymentService paymentService = new PaymentService
//    @Autowired
    private PaymentService paymentService;
//    breaks single responsibility principle ,instead of this do dependency injection

//    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

  //  @Autowired //wiring of both objects
//    in case of one constructor no need to pass annotation autowired,but in case of field and setter you need to pass annotation Autowired
//    if we have orderservice and we make
    public OrderService(@Qualifier("upiPayment") PaymentService paymentService){
        this.paymentService  = paymentService;

    }


    public void placeOrder(){
        System.out.println("place Order");
    }
}
