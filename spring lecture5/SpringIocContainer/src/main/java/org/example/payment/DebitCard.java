package org.example.payment;

public class DebitCard implements PaymentService{

    public void pay(){
        System.out.println("payment via debitcard");
    }
}
