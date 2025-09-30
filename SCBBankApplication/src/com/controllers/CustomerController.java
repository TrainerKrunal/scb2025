package com.controllers;

import com.beans.Customer;
import com.exceptions.CustomerException;
import com.helpers.CustomerDataValidator;
import com.helpers.helper;
import com.serviceImpl.CustomerServiceImpl;

import java.util.Scanner;

public class CustomerController {

    CustomerServiceImpl service = new CustomerServiceImpl();
    Scanner scr = new Scanner(System.in);

    public void addCustomer(){
        System.out.println("Enter Customer Details:");
        System.out.println("Enter Customer Name :");
        String name = scr.next();
        try{
            if(CustomerDataValidator.nameValidator(name)){
                System.out.println("Enter Customer Email:");
                String email = scr.next();
                if(CustomerDataValidator.emailValidator(email)){
                    System.out.println("Enter Customer Contact No:");
                    String contact = scr.next();
                    if(CustomerDataValidator.contactValidator(contact)){
                        System.out.println("Enter Customer Account Type:");
                        String accountType = scr.next();
                        if(CustomerDataValidator.accountTypeValidator(accountType)){
                            int customerid = helper.generateCustomerId();
                            System.out.println("Customer added successfully with id : " + customerid);
                            Customer cust = new Customer();
                            cust.setCustomerId(customerid);
                            cust.setName(name);
                            cust.setEmail(email);
                            cust.setContact(contact);
                            cust.setAccountType(accountType);
                            service.addCustomer(cust);
                        }
                    }
                }
            }
        }
        catch (CustomerException e){
            System.out.println(e);
        }
    }

    public void displayCustomers(){
        service.displayCustomers();
    }

    public void searchCustomer(Scanner sc){
        System.out.println("Enter Customer ID to search :");
        int customerId = sc.nextInt();
        service.searchCustomer(customerId);
    }

    public  void deleteCustomer(Scanner sc){
        System.out.println("Enter Customer ID to delete:");
        int customerId = sc.nextInt();
        service.deleteCustomer(customerId);
    }
}
