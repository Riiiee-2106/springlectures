package org.example;

import org.example.Random.A;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        PaymentService ps = context.getBean(PaymentService.class);
        OrderService os = context.getBean(OrderService.class);

        os.placeOrder();

//        A a = new A(new B(new A));  we can not add dependency like this -

//            A a = new A();

    }
}