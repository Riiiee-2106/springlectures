package org.example.Payment;

public class UpiPayment implements Payment{
    @Override
    public void pay(){
        System.out.println("payment via upi");
    }
}
