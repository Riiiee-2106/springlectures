package com.springbootcourse2.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExampleApplication.class, args);


		System.out.println("Hello World");

//		but i dont want to call it manually -
//		HelloController controller = new HelloController ();
//
//		System.out.println(controller.hello());
	}

}
