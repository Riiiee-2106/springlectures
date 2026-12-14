package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//@Component
@Scope("prototype")
public class CartService implements BeanNameAware, ApplicationContextAware , DisposableBean /* implements InitializingBean*/ {

    Map<Integer,String> mp ;

    public CartService(){
        mp = new HashMap<>();
        System.out.println("cartservice constructor called");
    }



    @Override
    public void setBeanName(String name) {
        System.out.println("the bean name is "+name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("application context name is "+applicationContext.getClass());

    }

    //after creating object


    //we call initialization method
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initialization callback - bean is ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"Rohit");
//    }
    //before calling method

//    public void start(){
//        System.out.println(" bean is ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"Rohit");
//
//    }


    @PostConstruct  //
    public void start2(){
        System.out.println(" bean is ready");
        mp.put(1,"Aditya");
        mp.put(2,"Rohit");
    }
    public void addToCart(){
        System.out.println("added to cart");
    }

    public String getValue(int key){
        return mp.get(key);
    }

    @Override
    public void destroy() throws Exception{
        mp.clear();
        System.out.println("Bean is getting destroyed");
    }

//    public void stop(){
//        mp.clear();
//        System.out.println("Bean is getting destroyed");
//    }

    @PreDestroy
    public void stop(){
        mp.clear();
        System.out.println("bean is getting destroyed");
    }


}
