package com.example.scb.chennai.denali.springsecurity.controllers;

import com.example.scb.chennai.denali.springsecurity.entities.Customer;
import com.example.scb.chennai.denali.springsecurity.services.CustomerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {


    CustomerServices services;

    @Autowired
    public  AccountController(CustomerServices services){
        this.services = services;
    }
    @GetMapping("/accounts")
    public String getAccountDetails(){
        return  "Account Details from DB";
    }

    @GetMapping("/accounts/{username}")
    public UserDetails getByUserName(@PathVariable  String username){
        UserDetails user = services.loadUserByUsername(username);
        return  user;

    }
}
