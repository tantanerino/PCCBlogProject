package com.example.demo.controller;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;
import com.example.demo.service.UserManager;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserManager userManager;

    public UserController(UserManager userManager){
        this.userManager = userManager;
    }

    @PostMapping
    public void createUser(@RequestBody User user) {
        userManager.addUser(user.getId(), user.getName());
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userManager.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userManager.viewUserById(id);
    }

    

    @PatchMapping("/{id}")
    public void updateUser(@PathVariable int id, @RequestParam String newName) {
        userManager.modifyUsers(id, newName);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id) {
        userManager.deleteUser(id);
    }

}
