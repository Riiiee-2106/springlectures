package org.example;


import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

//@Component("userBean")
public class UserService implements BeanNameAware, ApplicationContextAware /*functional interface */ {

    public UserService() {
        System.out.println("User service constructor called ");
    }


    //spring calls these method -->callbacks method
    @Override
    public void setBeanName(String name) { //used in logs - to see bean name,if we use xml and annotation both in same application, and i want to see which bean it is coming from we see it through BeanName
        System.out.println("bean name is "+name);
    }

    public String getBean(){
        return "userBean";
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application context name is "+applicationContext.getClass());
    }
}

