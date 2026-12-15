package com.example.springbootCRUDProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude={DataSourceAutoConfiguration.class})
public class SpringbootCrudProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootCrudProjectApplication.class, args);

		System.out.println("hello world");
	}

}
