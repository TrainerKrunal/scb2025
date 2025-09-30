package com.example.scb.chennai.denali.springbootdemo.entities;

public class HelloWorldEntity {

    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HelloWorldEntity(String msg){
        this.message=msg;
    }
}
