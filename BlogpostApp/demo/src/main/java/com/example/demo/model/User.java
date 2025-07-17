package com.example.demo.model;
import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    //private ArrayList<BlogPost> blogPosts;
    private List<BlogPost> blogPosts = new ArrayList<>();


    public User(){
        
    }

    // Constructor
    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.blogPosts = new ArrayList<>();
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    public void addBlogPost(String title, String entry){
        blogPosts.add(new BlogPost(title, entry));
    }

    public List<BlogPost> getBlogPosts() {
        return blogPosts;
    }

}
