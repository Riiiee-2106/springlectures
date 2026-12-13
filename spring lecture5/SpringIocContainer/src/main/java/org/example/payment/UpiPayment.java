package org.example.payment;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("upiPayment")
public class UpiPayment implements PaymentService{

    public void pay(){
        System.out.println("payment via upi");
    }
}
