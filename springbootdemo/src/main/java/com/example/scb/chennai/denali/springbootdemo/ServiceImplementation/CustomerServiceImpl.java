package com.example.scb.chennai.denali.springbootdemo.ServiceImplementation;

import com.example.scb.chennai.denali.springbootdemo.entities.Customer;
import com.example.scb.chennai.denali.springbootdemo.services.ICustomerService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {

    public  List<Customer> customers;

    public CustomerServiceImpl(){

        Customer one = new Customer(1,"Krunal","a@a.com",98765432,"Current");
        Customer two = new Customer(2,"John","j@a.com",98765412,"Savings");
        Customer three = new Customer(3,"Rachel","r@a.com",89765432,"Savings");

        customers = new ArrayList<Customer>();
        customers.add(one);
        customers.add(two);
        customers.add(three);

    }
    @Override
    public String addCustomer(Customer c) {
        customers.add(c);
        return "SUCCESS";
    }

    @Override
    public List<Customer> getAllCustomers() {
       return  customers;
    }

    @Override
    public Customer getCustomerById(int id) {
        for(Customer customer: customers){
            if(customer.getId()==id){
                return  customer;
            }

        }
        return  null;
    }

    @Override
    public String updateCustomer(int id, Customer c) {
       for(int i=0;i<customers.size();i++){
           Customer cust = customers.get(i);
           if(cust.getId() == id){
               customers.set(i,c);

           }
       }
       return "SUCCESS";
    }

    @Override
    public void deleteCustomer(int id){
        for(Customer customer: customers){
            if(customer.getId() == id){
                customers.remove(customer);
            }
        }
    }
}
