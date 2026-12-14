package org.example;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
//appconfig is also a component which gets managed by ioc container

public class AppConfig {

//public void demo(){
//    System.out.println("Demo");
//}


//    @Bean(initMethod = "start" ,destroyMethod = "stop" )
//    public CartService getCartBean(){
//        return new CartService();
//    }
//

}
