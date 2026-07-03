package com.example.lab3062;

public class Note {
    //Attribute
    String title;
    String content;
    String createdData;
    //Method
    public void getSummary(){
        System.out.println(title+":"+content+"("+createdData+")");
    }
}
