package org.example;

import org.example.notification.EmailService;
import org.example.notification.NotificationService;
import org.example.notification.PopUpNotification;

public class OrderService {


//    NotificationService notification = new PopUpNotification();


    NotificationService notification;


//    setter
    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }

    //                        pass concrete object -->dependency injection(better unit testing)


    public OrderService(NotificationService notification){
        this.notification = notification;
    }

//    order service is being dependent on emailservice, as email object is not created we cannot call placeorder


//    order service is creating emailservice object, creating its own dependencies

//    tigthly coupled -- when order service want to send notification it can give email notifications only, no other type of notification

//    concrete class -->emailservice

//    instead of interacting with concrete class we should always work with interfaces

//    open close principal break

//    it is still breaking design prinicpal - order should have order methods , and not any other dependencies
//    two design principals break -
//    1. open close principal - youre also creating your dependency
//    2. single responsibility principal --> as why creating something else on orderservice



//    to solve these problems -

    public void placeOrder(){
        System.out.println("Order placed");
        notification.sendNotification();
    }
}
