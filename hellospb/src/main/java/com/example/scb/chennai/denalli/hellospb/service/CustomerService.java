package com.example.scb.chennai.denalli.hellospb.service;


import com.example.scb.chennai.denalli.hellospb.models.Customer;
import com.example.scb.chennai.denalli.hellospb.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    @Autowired
    public void setCustomerRepository(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers(){
        List<Customer> customers=customerRepository.findAll();
        return customers;
    }

    public Customer getCustomerById(int id){
        Customer customer=null;
        Optional<Customer> optionalCustomer=customerRepository.findById(id);
        if(optionalCustomer.isPresent()){
            customer=optionalCustomer.get();
        }
        return customer;
    }

    public String addCustomer(Customer c){
        Customer addedCustomer=customerRepository.save(c);
        if(addedCustomer!=null){
            return "SUCCESS";
        }
        else{
            return "FAILURE";
        }
    }

    public String updateCustomer(Customer updatedCustomer,int id){

        updatedCustomer.setId(id);
        Customer customer=customerRepository.save(updatedCustomer);
        if(customer!=null){
            return "SUCCESS";
        }
        else{
            return "FAILURE";
        }


    }

    public String deleteCustomer(int id){
        String status="Not Deleted";

        Customer customerToBeDeleted=getCustomerById(id);
        if (customerToBeDeleted!=null){
            customerRepository.delete(customerToBeDeleted);
            status="Deleted";
        }
        else{
            status="Not Found";
        }
        return status;

    }

}
