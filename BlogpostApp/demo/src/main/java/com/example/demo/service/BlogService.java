package com.example.demo.service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;
import com.example.demo.repository.BlogPostRepository;
import com.example.demo.repository.UserRepository;

@Service
public class BlogService {
 
    public UserService userService;
    BlogPostRepository blogPostRepository;
    UserRepository userRepository;

    @Autowired
    public BlogService(BlogPostRepository blogPostRepository, UserRepository userRepository) {
        this.blogPostRepository = blogPostRepository;
        this.userRepository = userRepository;
    }

    public BlogService() {
        // Constructor logic if needed
    }

    // Get all blog posts from all users
     public List<BlogPost> getBlogPosts() {

        ArrayList<BlogPost> allBlogs = new ArrayList<>();
        for (User user : userService.viewAllUsers()) {
            // Add all blog posts from each user to the allBlogs list
            allBlogs.addAll(user.getBlogPosts());

        }
        return allBlogs;


    }

    // Add a blog post to a user
    public void addBlogPost(Long userId, String title, String entry) {
        
        
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Blog post title cannot be empty.");
        }    
        if (entry == null || entry.trim().isEmpty()) {
            throw new IllegalArgumentException("Blog post title cannot be empty.");
        }          

        User user = userRepository.findByUserId(userId);
        if(user == null){
            throw new RuntimeException("User not found with ID: " + userId);
        }

        BlogPost blogPost = new BlogPost(title, entry);         
        blogPost.setTitle(title);
        blogPost.setEntry(entry);
        blogPost.setCreatedDate(LocalDateTime.now());
        blogPost.setUser(user);
        blogPostRepository.save(blogPost);
    }

    //modify blogposts
    public BlogPost modifyBlogPosts(Long userId, Long postId, String newTitle, String newEntry) {
        User user = userRepository.findByUserId(userId);
        if(user == null){
            throw new RuntimeException("User field Null");
        }
        BlogPost post = blogPostRepository.findByPostId(postId);
        if(!post.getUser().getId().equals(userId)){
            throw new RuntimeException("Post does not belong to user");
        }
        if(newTitle != null && !newTitle.trim().isEmpty()){
            post.setTitle(newTitle);
        }
        if(newEntry != null && !newEntry.trim().isEmpty()){
            post.setEntry(newEntry);
        }
        
        return blogPostRepository.save(post);
    }

    public void deleteBlogPost(Long userId, Long postId) {
        User user = userRepository.findByUserId(userId);
        BlogPost blogPost = blogPostRepository.findByPostId(postId);
        if(blogPost == null){
            throw new RuntimeException("Blog post not found");
        }
        if (user == null) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        if(!blogPost.getUser().getId().equals(userId)){
            throw new RuntimeException("Blog post does not belong to user with ID: " + userId);
        }
        blogPostRepository.delete(blogPost);
    }

    public List<BlogPost> viewBlogPostsByUserId(Long userId) {
        return blogPostRepository.findByUserId(userId);
    }
}
