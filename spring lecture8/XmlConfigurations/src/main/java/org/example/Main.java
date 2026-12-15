package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        //OrderService order = context.getBean(OrderService.class);


        //getBean By name/id
//        OrderService order = (OrderService) context.getBean("orderService");


        //get bean by type
       // OrderService orderService = context.getBean(OrderService.class); //this will only work if unique bean ,not in case of duplicates


//        OrderService orderService  = context.getBean("orderService",OrderService.class);
//
//        orderService.placeOrder();

//        PaymentService ps = context.getBean("paymentService",PaymentService.class);

        UserService user = context.getBean(UserService.class);
//        System.out.println(user.getUserName());

        context.close();
    }
}