package org.example;

import org.example.notification.EmailService;
import org.example.notification.NotificationService;

import javax.management.Notification;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                                    //if  i want to change obejct simply i will change the new EmailService to PopUpNotification
        NotificationService Ns = new EmailService();

        OrderService order = new OrderService(Ns);
        order.setNotification(Ns);
        order.placeOrder();


//        if we will create all objects in main -->main will get complicated (we will answer this in spring core
//   dont create your own dependency get your dependency.

    }
}

//a class should ask what it needs ,and not build everything itself
