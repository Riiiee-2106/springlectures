package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@ComponentScan
@Configuration
public class AppConfig {


//    to call getUser method spring needs to create AppConfig class object , but we can't create AppConfig.class object,so internally spring creates and manages AppConfig class object as well - it also uses @Component internally

//    @Bean
//    public User getUser(){
//
//    }
}
