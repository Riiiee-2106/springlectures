package org.example.payment;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Primary //we use annotation primary if multiple dependencies act as component , so which dependency to inject
public class CashPayment implements PaymentService{

    public void pay(){
        System.out.println("payment via cash");
    }

}
