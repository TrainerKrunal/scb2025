package com.example.scb.chennai.denali.springbootdemo.ServiceImplementation;

import com.example.scb.chennai.denali.springbootdemo.entities.User;
import com.example.scb.chennai.denali.springbootdemo.repository.UserRepository;
import com.example.scb.chennai.denali.springbootdemo.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {


    private final UserRepository repo;

    @Autowired
    public  UserServiceImpl(UserRepository repo){
        this.repo = repo;
    }
    @Override
    public User addUser(User user) {
        return  repo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
      //  return repo.findAll();
        List<User> users = repo.findAll();
        return  users;
    }

    @Override
    public User getUserById(int id) {
//        if(repo.findById(id).isPresent()){
//            return repo.findById(id).get();
//        }
//        else{
//            return  null;
//        }
        User user = null;
        Optional<User> optionalUser = repo.findById(id);
        if(optionalUser.isPresent()){
            user = optionalUser.get();
        }
        return  user;
    }

    @Override
    public boolean deleteById(int id) {
        if(repo.findById(id).isPresent()){
            repo.deleteById(id);
            return  true;
        }
        else{
            return false;
        }
    }

    @Override
    public User updateUser(User user, int id) {
       User old = repo.findById(id).get();
       old.setName(user.getName());
       old.setAccountType(user.getAccountType());
       return  repo.save(old);
    }
}
