package com.example.scb.chennai.denali.springsecurity.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardsController {

    @GetMapping("/cards")
    public String getCardDetails(){
        return "Card Details from DB";
    }
}
