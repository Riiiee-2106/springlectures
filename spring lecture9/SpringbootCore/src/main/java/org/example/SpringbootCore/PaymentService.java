package org.example.SpringbootCore;


import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay(){
        System.out.println("paying for order");
    }

}
