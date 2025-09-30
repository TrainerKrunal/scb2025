package com.example.scb.chennai.denali.springbootdemo.services;

import com.example.scb.chennai.denali.springbootdemo.entities.Customer;

import  java.util.*;

public interface ICustomerService {

    public String addCustomer(Customer c);
    public List<Customer> getAllCustomers();

    public  Customer getCustomerById(int id);

    public String updateCustomer(int id,Customer c);

    public  void deleteCustomer(int id);

}
