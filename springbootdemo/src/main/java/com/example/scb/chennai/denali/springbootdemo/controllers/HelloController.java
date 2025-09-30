package com.example.scb.chennai.denali.springbootdemo.controllers;

import com.example.scb.chennai.denali.springbootdemo.entities.HelloWorldEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HelloController {

    @RequestMapping(path="/hello",method = RequestMethod.GET)
    public String helloWorld(){
        return  "hey, springboot world!";
    }

    @GetMapping("/welcome")
    public String welcomeMessage(){
        return "Welcome to Standard Chartered!";
    }

    @GetMapping("/names")
    public List<String> getCadidateNames()
    {
     List<String> names = new ArrayList<>();
         names.add("Mitali");
        names.add("Kamya");
        names.add("Punkit");
        names.add("Ankit");
        return names;
    }

    @GetMapping("/users/{id}")
    public String getCustomerById(@PathVariable  int id){
        String message = "user at id#" + id + "is Krunal";
        return  message;
    }

    @GetMapping("/orders")
    public String testRequestParameters(@RequestParam  int id){
        String message = "user at id#" + id + "is Krunal";
        return  message;
    }

    @GetMapping("/hello-world-entity")
    public HelloWorldEntity myCustomMessage(){
        return  new HelloWorldEntity("Hey I am an entity message!");
    }

    @GetMapping("/users/{id}/{name}")
    public String getCustomerByIdandName(@PathVariable  int id,@PathVariable String name){
        String message = "user at id#" + id + "is " + name;
        return  message;
    }

}
