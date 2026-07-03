package com.example.lab3062;

public class User {
    //Attribute
    String name;
    int age;
    String gender;
    String UserLogin;
    String UserPassword;
    //Method
    public void login(){
        System.out.println(UserLogin+UserPassword);
    }
    public void EnterInformation(){
        System.out.println(name+age+gender);
    }
}
