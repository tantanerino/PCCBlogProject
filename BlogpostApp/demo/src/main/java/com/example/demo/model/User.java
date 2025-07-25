package com.example.demo.model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "[User]")
public class User {
    //private int id;
    //private ArrayList<BlogPost> blogPosts;
    //private List<BlogPost> blogPosts = new ArrayList<>();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserId")
    @JsonProperty("userId")
    private Long userId;

    @Column(name = "UserName", nullable = false)
    @JsonProperty("name")
    private String name;

    @Column(name = "UserEmail", nullable = false, unique = true)
    @JsonProperty("email")
    private String email;

    @Column(name = "CreatedDt")
    @JsonProperty("createdDate")
    private LocalDateTime createdDate;

    @Column(name = "DOB")
    @JsonProperty("dateOfBirth")
    private Date dateOfBirth;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<BlogPost> blogPosts;

    public User(){
        
    }

    // Constructor
    public User(long userId, String name) {
        this.userId = userId;
        this.name = name;
        this.blogPosts = new ArrayList<>();
    }

    // Getter for ID
    public Long getId() {
        return userId;
    }

    // Setter for ID
    public void setId(Long userId) {
        this.userId = userId;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setUserName(String name) {
        this.name = name;
    }

    public void addBlogPost(String title, String entry){
        blogPosts.add(new BlogPost(title, entry));
    }

    public List<BlogPost> getBlogPosts() {
        return blogPosts;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCreatedDt(java.sql.Date date) {
        this.createdDate = date.toLocalDate().atStartOfDay();
    }

}
