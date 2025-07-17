package com.example.demo.controller;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;
//import com.example.demo.model.User;
import com.example.demo.service.UserManager;

//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/posts")
public class BlogPostController {

    private final UserManager userManager;

    public BlogPostController(UserManager userManager) {
        this.userManager = userManager;
    }

    // Get all blog posts
    @GetMapping
    public List<BlogPost> getAllPosts() {

        UserManager temp = new UserManager();

        return temp.getBlogPosts();
    }

    @GetMapping("/{userId}")
    public List<BlogPost> getPostsByUserId(@PathVariable int userId) {
        for (User user : userManager.getAllUsers()) {
            if (user.getId() == userId) {
                return user.getBlogPosts();
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // Add a blog post to a user
    @PostMapping("/{userId}")
    public void addPost(@PathVariable int userId, @RequestBody BlogPost post) {
        userManager.addBlogPost(userId, post);
    }
    // Modify a blog post by user ID and title
    @PatchMapping("/{userId}/{title}")
    public void modifyPost(@PathVariable int userId, @PathVariable String title, @RequestBody String entry) {
        userManager.modifyBlogPosts(userId, title, entry);
    }

    // Delete a blog post by title
    @DeleteMapping("/{title}")
    public void deletePost(@PathVariable String title) {
        userManager.deleteBlogPost(title);
    }
    
}

