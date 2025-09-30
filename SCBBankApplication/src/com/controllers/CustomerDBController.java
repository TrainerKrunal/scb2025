package com.controllers;

import com.beans.Customer;
import com.exceptions.CustomerException;
import com.helpers.CustomerDataValidator;
import com.serviceImpl.CustomerDBServiceImpl;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class CustomerDBController {
    CustomerDBServiceImpl dbservice = new CustomerDBServiceImpl();
    Scanner scr = new Scanner(System.in);

    public void addCustomer(){
        System.out.println("Enter customer details : ");
        System.out.println("Enter name : ");
        String name = scr.next();
        try{
            if(CustomerDataValidator.nameValidator(name)){
                System.out.println("Enter Contact : ");
                String contact = scr.next();
                if(CustomerDataValidator.contactValidator(contact)){
                    System.out.println("Enter email: ");
                    String email = scr.next();
                    if(CustomerDataValidator.emailValidator(email)){
                        System.out.println("Enter customer account type (Savings or Current) ");
                        String accountType = scr.next();
                        if(CustomerDataValidator.accountTypeValidator(accountType)){
                            Customer cust = new Customer();
                            cust.setName(name);
                            cust.setEmail(email);
                            cust.setContact(contact);
                            cust.setAccountType(accountType);
                            dbservice.addCustomer(cust);
                        }

                    }

                }
            }
        }
        catch (CustomerException exception){
            System.out.println(exception);
        }

    }

    public  void displayCustomers(){
        List<Customer> arr = dbservice.displayCustomers();
        Iterator<Customer> itr = arr.iterator();
        while ((itr.hasNext())){
            System.out.println(itr.next());
        }
    }

    public void searchCustomer(Scanner scr){
        System.out.println("Enter Customer Id :");
        int customerId = scr.nextInt();
        Customer customer = dbservice.searhCustomer(customerId);
        if (customer != null){
            System.out.println(customer);
        }
        else {
            System.out.println("Customer Does not exist");

        }
    }

    public  void deleteCustomer(Scanner scr){
        System.out.println("Enter customer id to be deleted ");
        int customerId = scr.nextInt();
        dbservice.deleteCustomer(customerId);
    }
}
