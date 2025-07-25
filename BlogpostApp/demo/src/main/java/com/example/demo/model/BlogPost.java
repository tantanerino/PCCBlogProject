package com.example.demo.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "BlogPost")
public class BlogPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PostId")
    @JsonProperty("postId")
    private Long postId;

    @Column(name = "PostName", nullable = false)
    @JsonProperty("title")
    private String title;

    @Column(name = "PostEntry", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    @JsonProperty("entry")
    private String entry;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "UserId", nullable = false)
    //@JsonProperty("userId")
    @JsonIgnore
    private User user;
 
    @Column(name = "CreatedDt")
    @JsonProperty("createdDate")
    @CreationTimestamp

    private LocalDateTime createdDate;
    public String getTitle() {
        return title;
    }

    public BlogPost(){

    }
    public BlogPost(String title, String entry) {
        this.title = title;
        this.entry = entry;
    }
    

    public String getEntry() {
        return entry;
    }

    public void setTitle(String newTitle){
        this.title = newTitle;
    }

    public void setEntry(String newEntry){
        this.entry = newEntry;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public Long getPostId(){
        return postId;
    }

    public void setPostId(Long postId){
        this.postId = postId;
    }
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    
}

