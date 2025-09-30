package com.example.scb.chennai.denali.springsecurity.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {

    @GetMapping("/contact")
    public  String saveContactDetails(){
        return  "Contact stored in DB";
    }
}
