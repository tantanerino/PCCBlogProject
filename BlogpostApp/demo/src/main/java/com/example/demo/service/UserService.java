package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

//import com.example.demo.model.BlogPost;
import com.example.demo.model.User;


@Service
public class UserService{

    public static List<User> users = new ArrayList<>();
    
    //Constructor
    public UserService(){}

    public void addUser(int id, String name) {
        for (User user : users) {
            if (user.getId() == id) {
                throw new RuntimeException("User with ID " + id + " already exists.");
            }
            else if(user.getName() == name) {
                throw new RuntimeException("User with name " + name + " already exists.");
            }
        }
        users.add(new User(id, name));
    }

    public List<User> getAllUsers() {
        return users;
    }
    
    //view users by id
    public User viewUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        throw new RuntimeException("User not found with ID: " + id);
    }

    public void modifyUsers(int id, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("New name cannot be empty.");
        }
        for (User user : users) {
            if (user.getId() == id) {
                user.setName(newName);
                return;
            }
        }
        throw new RuntimeException("User not found with ID: " + id); //Throws an error if user is not found
        
    }

    public void deleteUser(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                users.remove(user);
                return;
            }
        }
        throw new RuntimeException("User not found ID: " + id); //Throws an error if user is not found
    }  

}
