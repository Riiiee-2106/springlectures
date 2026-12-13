package com.springbootcourse2.example;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


//controller are gateway of endpoints
@RestController
public class HelloController {
    /* if someone called  /hello -->which method will get called
        if someone called /order -->which method will be coalled
     */


    //i want if someone passed the hello endpoint this particular method sjould be called
    @GetMapping("/hello")
    public String hello() {
        return "<h1>hello world</h1";
    }

    @GetMapping("bye!")
    public String sayBye(){
        return "<h1>Bye!</h1>";
    }
}