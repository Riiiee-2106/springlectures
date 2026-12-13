package org.example;


//here i can't apply @Component  -->constructor logic is complicated as name and age is not passed
//we need to tell name and age of User
public class User {

    private String name;
    private int age;


    public User(String name, int age) {
        this.name = name;
        this.age = age;

    }
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }


//    also third party jars cannot be written - they're read only files,so still we cannot use component above it


}
