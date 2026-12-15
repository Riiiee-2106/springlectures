package org.example.Payment;

public class CashPayment implements Payment{
    @Override
    public void pay(){
        System.out.println("payment via cash");
    }
}
