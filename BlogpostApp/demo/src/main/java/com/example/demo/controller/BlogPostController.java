package com.example.demo.controller;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;
//import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.example.demo.service.BlogService;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/posts")
public class BlogPostController {

    private final UserService userService;
    private final BlogService blogService;

    public BlogPostController(UserService userManager, BlogService blogService) {
        this.userService = userManager;
        this.blogService = blogService;
    }

    // Get all blog posts
    @GetMapping
    public List<BlogPost> getAllPosts() {

        return blogService.getBlogPosts();

    }

    @GetMapping("/{userId}")
    public List<BlogPost> getPostsByUserId(@PathVariable int userId) {
        for (User user : userService.viewAllUsers()) {
            if (user.getId() == userId) {
                return user.getBlogPosts();
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // Add a blog post to a user
    @PostMapping("/{userId}")
    public void addPost(@PathVariable Long userId, @RequestBody Map<String, String> body) {
        String title = body.get("title");
        String entry = body.get("entry");
        blogService.addBlogPost(userId, title, entry);
    }
    // Modify a blog post by user ID and title
    @PatchMapping("/{userId}/{postId}")
    public void modifyPost(@PathVariable Long userId, @PathVariable Long postId, @RequestBody Map<String, String> body) {
        String newTitle = body.get("title");
        String newEntry = body.get("entry");
        blogService.modifyBlogPosts(userId, postId, newTitle, newEntry);
    }


    // Delete a blog post by title
    @DeleteMapping("/{userId}/{postId}")
    public void deletePost(@PathVariable Long userId, @PathVariable Long postId) {
        blogService.deleteBlogPost(userId, postId);
    }
    
}

