package com.example.scb.chennai.denali.springbootdemo;

import com.example.scb.chennai.denali.springbootdemo.ServiceImplementation.UserServiceImpl;
import com.example.scb.chennai.denali.springbootdemo.entities.User;
import com.example.scb.chennai.denali.springbootdemo.repository.UserRepository;
import org.junit.jupiter.api.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class UserServiceTest {


    @Mock   //fake dependency
    private UserRepository userRepo;


    @InjectMocks
    private UserServiceImpl userService;


    User u1 = new User(1001,"Krunal","a@a.com","Current",99887766L, LocalDate.now());
    User u2 = new User(1002,"John","j@a.com","Saving",99887755L, LocalDate.now());
    User u3 = new User(1003,"Mike","m@a.com","Current",99887744L, LocalDate.now());


    private  AutoCloseable closeable;
    @BeforeEach
    public void setUp(){
        //MockitoAnnotations.initMocks(this); //deprecated

        // returns AutoCloseable "session" object that manages the mocks created from @Mock,@InjectMocks
        closeable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach()
    public  void cleanUp() throws  Exception{
        closeable.close(); // ends the session and clears any resources Mockito used.
    }

   @DisplayName("getAllUsers() returns 3 users and 200 OK Payload")
    @Test
    public void getAllUsers_success(){
       //Mock
        List<User> users = new ArrayList<>(Arrays.asList(u1,u2,u3));

        //Mock method to check what getAllUsers() returns
       when(userRepo.findAll()).thenReturn(users);

       //When
       //calling an actual method of userServiceImpl.getAllUsers()
       List<User> userReturned = userService.getAllUsers();

       //Then
       Assertions.assertNotNull(userReturned);
       Assertions.assertEquals(userReturned.size(),3);
       Assertions.assertEquals(userReturned.get(1).getEmail(),"j@a.com");

       Mockito.verify(userRepo).findAll(); // interaction check


    }

    @DisplayName("getUserById(1003) returns Mike")
    @Test
    public void getUserById_success(){
       //Mock
        User user = u3;
        when(userRepo.findById(1003)).thenReturn(Optional.of(user));

        //When
        User userReturned = userService.getUserById(1003);

        //Then
        Assertions.assertNotNull(userReturned);
        Assertions.assertEquals(userReturned.getAccountType(),"Current");
        Assertions.assertEquals(userReturned.getName(),"Mike");

        Mockito.verify(userRepo).findById(1003);

    }


    @Test
    public void adduser_success(){
       //Mock
        User user = u1;

        when(userRepo.save(user)).thenReturn((user));

        //When
        User result = userService.addUser(user);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(user,result);
        Mockito.verify(userRepo).save(user);
    }

    @Test
    public void updateUser_success(){
       User existing = new User();
       existing.setId(1003);
       existing.setName("Mike");
        existing.setAccountType("Current");

        Mockito.when(userRepo.findById(1003)).thenReturn(Optional.of(existing));
       Mockito.when(userRepo.save(existing)).thenReturn(existing);

       User newUser = new User();
       newUser.setName("Mike David");
       newUser.setAccountType("Savings");

       User result = userService.updateUser(newUser,1003);

       Assertions.assertNotNull(existing);
       Assertions.assertEquals("Mike David",newUser.getName());
       Assertions.assertEquals("Savings",newUser.getAccountType());

       Mockito.verify(userRepo).findById(1003);
       Mockito.verify(userRepo).save(existing);


    }

    @Test
    public void deleteUser_success(){
       User userToDelete = new User();
        Mockito.when(userRepo.findById(1003)).thenReturn(Optional.of(userToDelete));
       Mockito.doNothing().when(userRepo).deleteById(1003);
       boolean result = userService.deleteById(1003);

       Assertions.assertTrue(result);
       Mockito.verify(userRepo).findById(1003);
       Mockito.verify(userRepo).deleteById(1003);
    }


    @Test
    public  void deleteUser_failed(){

       when(userRepo.findById(1004)).thenReturn(Optional.empty());

       boolean result = userService.deleteById(1004);

       //Assert
        Assertions.assertFalse(result);
        Mockito.verify(userRepo).findById(1004);
       Mockito.verify(userRepo,never()).deleteById(anyInt()); //asserts that deleteById() was never called on userRepo
        Mockito.verifyNoMoreInteractions(userRepo); //asserts that there were no other unverified calls on userRepo
    }
}
