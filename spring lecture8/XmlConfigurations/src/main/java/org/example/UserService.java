package org.example;


import org.springframework.context.annotation.Scope;

import java.util.List;

//@Scope("prototype")
public class UserService {


//    private List<String> usernames;
    private String username;

    public UserService(){
        System.out.println("User service created");
    }





//    public UserService(List<String>usernames){//String username){
//    this.usernames = usernames;
//    }
//
//    public List<String> getUserNames(){
//        return usernames;
//    }

    public UserService(String username){
        this.username =username;
    }

    public String getUsername(){
        return username;
    }

    public void init(){
        System.out.println("post construct phase");
    }

    public void clean(){
        System.out.println("pre destroy phase");
    }
}


