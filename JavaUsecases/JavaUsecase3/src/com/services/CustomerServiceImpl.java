package com.services;

import com.beans.Customer;

import java.util.ArrayList;
import java.util.Iterator;

public class CustomerServiceImpl implements CustomerService{

    ArrayList<Customer> arr= new ArrayList<Customer>();
    @Override
    public void addCustomer(Customer customer) {

        arr.add(customer);

    }

    @Override
    public void displayCustomers() {

        Iterator<Customer> itr= arr.iterator();
        while(itr.hasNext())
            System.out.println(itr.next());

    }

    @Override
    public void searchCustomer(int customerId) {
        for (Customer s : arr) {
            if(s.getCustomerId()==customerId) {
                System.out.println(s);
                break;
            }
        }

    }

    @Override
    public void deleteCustomer(int customerId) {
        for (Customer s : arr) {
            if(s.getCustomerId()==customerId) {
                arr.remove(s);
                System.out.println("Customer deleted successfully with customer id = "+customerId);
                break;
            }
        }

    }
}
