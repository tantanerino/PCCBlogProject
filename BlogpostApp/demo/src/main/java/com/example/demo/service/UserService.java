package com.example.demo.service;
import java.sql.Date;
//import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import com.example.demo.model.BlogPost;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;


@Service
public class UserService{

    //public static List<User> users = new ArrayList<>();
    @Autowired
    private UserRepository userRepository;
    //Constructor
    public UserService(){}

    public void addUser(Long userId, String name, String email){
        /*if(userRepository.existsById(userId)){
            throw new RuntimeException("User with ID " + userId + " already exists.");
        }*/
        if(userRepository.existsByName(name)){
            throw new RuntimeException("User with name " + name + " already exists.");
        }
        if(userRepository.existsByEmail(email)){
            throw new RuntimeException("User with name " + email + " already exists.");
        }

        User newUser = new User();
        //newUser.setId(userId);
        newUser.setUserName(name);
        newUser.setEmail(email);
        newUser.setCreatedDt(new Date(userId)); // optional
        userRepository.save(newUser);
    }

    public List<User> viewAllUsers(){
        return userRepository.findAll();
    }
    
    //view users by id
    public User viewUserById(Long userId) {
        return userRepository.findByUserId(userId);
    }

    //Modify users by ID
    public void modifyUsers(Long userId, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("New name cannot be empty.");
        }
        
        User user = userRepository.findByUserId(userId);
        if (user == null) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        user.setUserName(newName);
        userRepository.save(user);
    }

    //Delete users by ID
    public void deleteUser(Long userId) {
        User user = userRepository.findByUserId(userId);
        if (user == null) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        userRepository.delete(user);
    }  

}
