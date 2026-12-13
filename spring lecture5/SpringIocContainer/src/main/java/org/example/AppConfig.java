package org.example;


import org.example.payment.DebitCard;
import org.example.payment.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration  //it is a special configuration class
@ComponentScan("org.example") //classes which need to be manages by spring are scanned by ComponentScan,it may be passed within which folder you need to scan  and sub folders, bydefault it checks same folder in which appconfig is present
public class AppConfig {

//    spring says you create object and then it will manage it
//    we create object in appconfig for all rules

    @Bean //this tells ioc that an object is created ,now manage it
    public User createUser(){
        return new User("Aditya",24);
    }

    @Bean
    @Qualifier
    public PaymentService createDebitCard(){
        return new DebitCard();
    }

//    @Bean
//    public OrderService createOrderService(@Qualifier("upiPayment") PaymentService paymentService){
//        return new OrderService(paymentService); //we dont need to pass autowired
//        }


    @Bean
    public OrderService createOrderService(@Qualifier("createDebitCard") PaymentService paymentService){
        //if we Autowire through setter we don't need to make a paymentService and then wire it to orderService
//        PaymentService paymentService = createDebitCard();
//        OrderService order = new OrderService(paymentService);
//        order.setPaymentService(paymentService);

        return new OrderService(paymentService);
        }
    }



