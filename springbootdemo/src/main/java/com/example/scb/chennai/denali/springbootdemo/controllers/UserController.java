package com.example.scb.chennai.denali.springbootdemo.controllers;

import com.example.scb.chennai.denali.springbootdemo.ServiceImplementation.UserServiceImpl;
import com.example.scb.chennai.denali.springbootdemo.entities.User;
import com.example.scb.chennai.denali.springbootdemo.services.IUserService;
import com.example.scb.chennai.denali.springbootdemo.utility.APISuccessPayload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    private final IUserService userService;

    @Autowired
    public  UserController(IUserService userService){
        this.userService = userService;
    }


    @GetMapping
    public ResponseEntity<APISuccessPayload> getAllUsers(){
        List<User> list = userService.getAllUsers();
        APISuccessPayload payload = new APISuccessPayload();
        payload.setBody(list);
        payload.setStatus(200);
        payload.setSuccess(true);
        payload.setException(false);
        payload.setMessage("User Found");

        ResponseEntity<APISuccessPayload> response = new ResponseEntity<APISuccessPayload>(payload, HttpStatus.OK);
        return  response;
    }


    @PostMapping
    public ResponseEntity<User> addNewUser(@RequestBody User user){
        User newUser = userService.addUser(user);
        return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getUserById(@PathVariable int id){
        User found = userService.getUserById(id);
        if (found != null){
            return  new ResponseEntity<Object>(found,HttpStatus.OK);
        }
        else{
            return  new ResponseEntity<Object>("User not available with given id",HttpStatus.NOT_FOUND);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteUserById(@PathVariable int id){
        if (userService.deleteById(id)){
            return new ResponseEntity<Object>("User Deleted Successfully",HttpStatus.OK);
        }
        else{
            return  new ResponseEntity<Object>("User not available with given id",HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateByUserid(@RequestBody User user, @PathVariable int id){
        return  new ResponseEntity<User>(userService.updateUser(user,id),HttpStatus.OK);

    }

}
