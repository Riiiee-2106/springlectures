package org.example.SpringbootCore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.json.BasicJsonParser;
import org.springframework.boot.json.JsonParser;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootCoreApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringbootCoreApplication.class);

OrderService orderService = context.getBean(OrderService.class);
//this is wrong as this is used in spring core
 orderService.placeOrder();
    }
//        @Bean
//         public UserService getUserServiceBean(){
//            return new UserService();
//        }

//


    }

