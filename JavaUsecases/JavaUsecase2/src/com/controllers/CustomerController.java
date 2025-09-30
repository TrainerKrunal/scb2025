package com.controllers;

import com.beans.Customer;
import com.exceptions.CustomerException;
import com.helpers.Helper;
import com.services.CustomerDataValidator;
import com.services.CustomerServiceImpl;

import java.util.Scanner;

public class CustomerController {
    CustomerServiceImpl service = new CustomerServiceImpl();
    Scanner scr = new Scanner(System.in);

    public void addCustomer() {

        System.out.println("Please enter customer details :");
        System.out.println("Enter name :");
        String name = scr.next();
        try {
            if (CustomerDataValidator.nameValidator(name)) {
                System.out.println("Enter email :");
                String email = scr.next();
                if (CustomerDataValidator.emailValidator(email)) {
                    System.out.println("Enter contact :");
                    String contact = scr.next();
                    if (CustomerDataValidator.contactValidator(contact)) {
                        System.out.println("Enter account type (Savings or Current):");
                        String accountType = scr.next();
                        if (CustomerDataValidator.accountTypeValidator(accountType)) {
                            int customerId = Helper.generateCustomerId();
                            System.out.println("Customer added suucessfully with customer id " + customerId);
                            Customer customer = new Customer();
                            customer.setCustomerId(customerId);
                            customer.setName(name);
                            customer.setEmail(email);
                            customer.setContact(contact);
                            customer.setAccountType(accountType);
                            service.addCustomer(customer);
                        }
                    }
                }

            }
        } catch (CustomerException exception) {
            System.out.println(exception);
        }

    }

    public void displayCustomers() {
        service.displayCustomers();
    }

    public void searchCustomer(Scanner scr) {
        System.out.println("Please enter customer id");
        int customerId = scr.nextInt();
        service.searchCustomer(customerId);

    }

    public void deleteCustomer(Scanner scr) {
        System.out.println("Please enter customer id to be deleted");
        int customerId = scr.nextInt();
        service.deleteCustomer(customerId);

    }

}

