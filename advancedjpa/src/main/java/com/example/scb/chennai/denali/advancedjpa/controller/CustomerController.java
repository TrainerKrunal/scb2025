package com.example.scb.chennai.denali.advancedjpa.controller;

import com.example.scb.chennai.denali.advancedjpa.model.Customer;
import com.example.scb.chennai.denali.advancedjpa.payload.APISuccessPayload;
import com.example.scb.chennai.denali.advancedjpa.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {

    private CustomerService customerService;

    @Autowired
    public void setCustomerService(CustomerService customerService) {

        this.customerService = customerService;
    }

    @GetMapping("/customers")
    public ResponseEntity<APISuccessPayload> getAllCustomers(){
        List<Customer> customers=customerService.getAllCustomers();
        HttpStatus status=HttpStatus.OK;
        APISuccessPayload payload=APISuccessPayload.build(customers,status,"Customers List Found");
        ResponseEntity<APISuccessPayload> response=new ResponseEntity<>(payload,status);
        return  response;
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<APISuccessPayload> getCustomerById(@PathVariable(name = "id") int id){
        Customer customer=customerService.getCustomerById(id);
        HttpStatus status=HttpStatus.OK;
        APISuccessPayload payload=APISuccessPayload.build(customer,status,"Customer Found");
        ResponseEntity<APISuccessPayload> response=new ResponseEntity<>(payload,status);
        return response;
    }

    @PostMapping("/customers")
    public ResponseEntity<APISuccessPayload> addCustomer(@RequestBody  Customer customer){
        String message=customerService.addCustomer(customer);
        HttpStatus status=HttpStatus.CREATED;
        APISuccessPayload payload=APISuccessPayload.build(message,status,message);
        ResponseEntity<APISuccessPayload> response=new ResponseEntity<>(payload,status);
        return response;
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<APISuccessPayload> updateCustomer(@RequestBody Customer customer,@PathVariable(name = "id") int id){
        String message=customerService.updateCustomer(customer,id);
        HttpStatus status=HttpStatus.NO_CONTENT;
        APISuccessPayload payload=APISuccessPayload.build(message,status,message);
        ResponseEntity<APISuccessPayload> response=new ResponseEntity<>(payload,status);
        return response;
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<APISuccessPayload> deleteCustomer(@PathVariable(name = "id") int id){
        String message=customerService.deleteCustomer(id);
        HttpStatus status=HttpStatus.NO_CONTENT;
        APISuccessPayload payload=APISuccessPayload.build(message,status,message);
        ResponseEntity<APISuccessPayload> response=new ResponseEntity<>(payload,status);
        return response;
    }
}
