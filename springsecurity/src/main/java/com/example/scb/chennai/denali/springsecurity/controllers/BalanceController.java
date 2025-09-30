package com.example.scb.chennai.denali.springsecurity.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {


    @GetMapping("/balance")
    public String getBalanceDetails(){
        return "This is Balance Details";
    }
}
