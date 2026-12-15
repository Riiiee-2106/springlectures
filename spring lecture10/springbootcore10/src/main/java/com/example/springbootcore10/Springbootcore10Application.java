package com.example.springbootcore10;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Springbootcore10Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Springbootcore10Application.class, args);

//		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
//
//		paymentGateway.setType(("Paytm"));
//		paymentGateway.setRetryCount(3);
//
//		System.out.println(paymentGateway.getType());
//		System.out.println(paymentGateway.getRetryCount());


		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);

//		System.out.println(paymentGateway.getType());
//		System.out.println(paymentGateway.getRetryCount());
//		System.out.println(paymentGateway.getTimeOut());
//		System.out.println(paymentGateway.isEnabled());





	}

}
