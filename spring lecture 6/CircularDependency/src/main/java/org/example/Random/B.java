package org.example.Random;

import org.springframework.stereotype.Component;

//@Component
public class B {

    private A a;

//    public B (A a){
//        this.a = a;
//    }

    public B(){
        System.out.println("b created");
        this.a = new A();
    }
}
