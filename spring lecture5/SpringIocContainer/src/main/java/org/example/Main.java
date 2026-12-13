package org.example;

import org.example.payment.DebitCard;
import org.example.payment.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.Order;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        //spring container is interface
//        rules are told within a different class AppConfig and pass its reflection to context




//        PaymentService service = new DebitCard();
//        OrderService order = new OrderService(service);
//        order.placeOrder();

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        User user =context.getBean(User.class);
        System.out.println(user.getName());
        System.out.println(user.getAge());




//        PaymentService ps = context.getBean((PaymentService.class));
//        ps.pay();

//        Student s1 = new Student();

//        Class<Student> c1 = Student.class;
//        reflection api
        /*this Class reference  is
        className = Student;
        fields = name,age;
        Constructor = Student()
        Method = getAttendance(),print()
        Annotation
         */
    }
}
/*//JAVA has a class which holds metadata of classes
class Student{
    private  String name;
    private int age;

    public Student(){

    }

    public void getAttendance(){

    }

    public void print(){

    }
}*/