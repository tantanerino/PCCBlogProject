package com.example.demo.model;

public class BlogPost {
    private String title;
    private String entry;

    public BlogPost(String title, String entry) {
        this.title = title;
        this.entry = entry;
    }

    public String getTitle() {
        return title;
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

    
    

}

