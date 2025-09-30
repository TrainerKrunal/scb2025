package com.example.scb.chennai.denali.springbootdemo.controllers;

import com.example.scb.chennai.denali.springbootdemo.ServiceImplementation.CustomerServiceImpl;
import com.example.scb.chennai.denali.springbootdemo.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/customers")
public class CustomerController {


    @Autowired
    private CustomerServiceImpl customerService;



   @GetMapping("/allcustomers")
    public List<Customer> getCustomers(){
        return  customerService.getAllCustomers();
    }

    @GetMapping("/customer/{id}")
    public Customer getCustomerById(@PathVariable int id){
       return  customerService.getCustomerById(id);
    }

    @PostMapping()
    public void addCustomer(@RequestBody Customer customer) {

       customerService.addCustomer(customer);
    }


    @PutMapping(value="/{id}")
    public void updateCustomer(@RequestBody Customer customer, @PathVariable int id) {
        customerService.updateCustomer(id, customer);
    }

   @DeleteMapping(value="/{id}")
    public void deleteCustomer(@PathVariable int id ) {
        customerService.deleteCustomer(id);
    }


}
