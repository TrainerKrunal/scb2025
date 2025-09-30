package com.services;

import com.beans.Customer;

import java.util.List;

public interface ICustomerDBService {

    public void addCustomer(Customer customer);
    public List<Customer> displayCustomers();
    public Customer searhCustomer(int customerId);

    public void deleteCustomer(int customerId);
}
