package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;

@Service
public class BlogService {
 
    public UserService userManager;

    public BlogService() {
        // Constructor logic if needed
    }

    public List<BlogPost> getBlogPosts() {

        ArrayList<BlogPost> allBlogs = new ArrayList<>();
        for (User user : userManager.getAllUsers()) {

                
            allBlogs.addAll(user.getBlogPosts());

        }

        return allBlogs;
    }

    public void addBlogPost(int userId, BlogPost post) {
        for (User user : userManager.getAllUsers()) {
            if (user.getId() == userId) {
                if (post.getTitle() == null || post.getTitle().trim().isEmpty()) {
                    throw new IllegalArgumentException("Blog post title cannot be empty.");
                }
                user.addBlogPost(post.getTitle(), post.getEntry());
                return;
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    //modify blogposts
    public List<BlogPost> modifyBlogPosts(int id, String title, String entry) {
        for (User user : userManager.getAllUsers()) {
            if (user.getId() == id) {
                for (BlogPost post : user.getBlogPosts()) {
                    if (post.getTitle().equalsIgnoreCase(title)) {
                        post.setEntry(entry);
                        return user.getBlogPosts();
                    }
                }
                throw new RuntimeException("Blog post not found with title: " + title);
            }
        }
        throw new RuntimeException("User or blog post not found");
    }
    
    //delete blogposts
    /* 
    public void deleteBlogPost(int id, String title) {
        for (User user : userManager.getAllUsers()) {
            if (user.getId() == id) {
                List<BlogPost> posts = user.getBlogPosts();
                for (BlogPost post : posts) {
                    if (post.getTitle().equalsIgnoreCase(title)) {
                        posts.remove(post);
                        return;
                    }
                }
                 throw new RuntimeException("Blog post not found with title: " + title);
            }
        }
        throw new RuntimeException("User not found"); //Throws an error if user is not found
    }*/

    public void deleteBlogPost(String title) {
        for (User user : userManager.getAllUsers()) {
            List<BlogPost> posts = user.getBlogPosts();
            for (BlogPost post : posts) {
                if (post.getTitle().equalsIgnoreCase(title)) {
                    posts.remove(post);
                    return;
                }
            }
        }
        throw new RuntimeException("Blog post not found with title: " + title);
    }


    //view blogposts by user id
    public List<BlogPost> viewBlogPostsId(int id) {
        for (User user : userManager.getAllUsers()) {
            if (user.getId() == id) {
                List<BlogPost> posts = user.getBlogPosts();
                
                return posts;
            }
        }
        throw new RuntimeException("User not found with ID: " + id);

    }
}
