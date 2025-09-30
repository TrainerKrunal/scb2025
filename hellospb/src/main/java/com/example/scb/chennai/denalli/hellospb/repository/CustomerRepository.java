package com.example.scb.chennai.denalli.hellospb.repository;

import com.example.scb.chennai.denalli.hellospb.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}