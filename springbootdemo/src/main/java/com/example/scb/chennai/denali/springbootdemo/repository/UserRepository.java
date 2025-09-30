package com.example.scb.chennai.denali.springbootdemo.repository;

import com.example.scb.chennai.denali.springbootdemo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
}
