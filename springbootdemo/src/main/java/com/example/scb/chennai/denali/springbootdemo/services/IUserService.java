package com.example.scb.chennai.denali.springbootdemo.services;

import com.example.scb.chennai.denali.springbootdemo.entities.User;

import java.util.List;

public interface IUserService {

    public User addUser(User user);
    public List<User> getAllUsers();

    public User getUserById(int id);

    public boolean deleteById(int id);

    public User updateUser(User user,int id);
}
