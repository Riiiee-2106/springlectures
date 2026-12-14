package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        by default beans are eager

        OrderService order = context.getBean(OrderService.class);
//        System.out.println("payment service not started yet");
        order.placeOrder();
        PaymentService ps = context.getBean(PaymentService.class);

    }

//    we can apply lazy in class and dependency

}