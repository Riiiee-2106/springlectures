package org.example.payment;

public class CreditCard implements PaymentService{

    public void pay(){
        System.out.println("payment via credit card");
    }
}
