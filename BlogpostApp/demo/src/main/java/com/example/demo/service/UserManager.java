package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.example.demo.model.BlogPost;
import com.example.demo.model.User;


@Service
public class UserManager{

    public static List<User> users = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    

    //Constructor
    public UserManager(){
        User fakeUser = new User(1, "Tanishq");
        
        fakeUser.addBlogPost("test", "test1");
        users.add(fakeUser);

    }

    public void addUser(int id, String name) {
        users.add(new User(id, name));
        System.out.println("User added successfully.");
    }
/* 
    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {
                System.out.println("ID: " + user.getId() + "\nName: " + user.getName());

                ArrayList<BlogPost> posts = user.getBlogPosts();
                if(posts.isEmpty()){
                    System.out.println("No posts created...");
                }
                else{
                    System.out.println("----Posts----");
                    
                    for(BlogPost post : posts){
                        System.out.println("    - " + post.getTitle());
                    }

                }
            }
        }
    }
*/
    public void modifyUsers(int id, String newName) {
        
        for (User user : users) {
            if (user.getId() == id) {
                user.setName(newName);
                return;
            }
        }
        throw new RuntimeException("User not found"); //Throws an error if user is not found
        
    }

    public void deleteUser(int findId){
        boolean userFound = false;
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {
                if(findId == user.getId()){

                    System.out.println("User Found!");
                    System.out.println("ID: " + user.getId() + "\nCurrent Name: " + user.getName());

                    System.out.print("Would you like to delete this user? (y/n): ");
                    String choice = scanner.next().toLowerCase();

                    if(choice.equals("y")){
                        
                        users.remove(user);

                        System.out.println("User Successfully Deleted!");
                    }
                    else{
                        System.out.println("No user deleted...");
                        break;
                    }
                    
                    userFound = true;
                    break;
                }
            }
        }
        if(!userFound){
            System.out.println("User not found...");
        
        }
    
    }


    /* 
    public void addBlogPost(int findId){
        boolean userFound = false;
        for(User user : users){
            if(findId == user.getId()){
                
                System.out.print("Enter the title of your blog: ");
                String title = scanner.nextLine();
                
                System.out.print("Enter the entry of your blog: ");
                String entry = scanner.nextLine();

                user.addBlogPost(title, entry);
                System.out.println("New blog post added successfully!");
                
                userFound = true;
                break;

            }
        }
        if(!userFound){
            System.out.println("User not found...");
        }
    }*/

    public void addBlogPost(int userId, BlogPost post) {
    for (User user : users) {
        if (user.getId() == userId) {
            user.addBlogPost(post.getTitle(), post.getEntry());
            return;
        }
    }
    throw new RuntimeException("User not found with ID: " + userId);
}

/* 
    public void viewAllBlogPost(){
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {

                
                ArrayList<BlogPost> blogs = user.getBlogPosts();
                if(blogs.isEmpty()){
                    System.out.println("No posts created...");
                }
                else{
                    System.out.println("----" + user.getName() + " Posts----");
                        
                    for(BlogPost blog : blogs){
                        System.out.println("- " + blog.getTitle());
                        System.out.println("Entry: " + blog.getEntry());
                    }

                }
                
            }
        }
    }
*/
    public void modifyBlogPost(int findId, String findTitle){

        boolean userFound = false;
        boolean titleFound = false;

        for(User user : users){
            
            if(findId == user.getId()){

                System.out.println("User found!");
                userFound = true;

                for(BlogPost blog : user.getBlogPosts()){

                    if(findTitle.equals(blog.getTitle())){

                        titleFound = true;

                        System.out.println("Blog found! What would you like to change? ");
                        System.out.println("1: Title");
                        System.out.println("2. Entry");
                        System.out.print("Choice: ");
                        int choice = scanner.nextInt();

                        if(choice == 1){
                            scanner.nextLine();
                            System.out.print("New title: ");
                            String newTitle = scanner.nextLine();

                            blog.setTitle(newTitle);
                        }
                        else if(choice == 2){
                            scanner.nextLine();
                            System.out.print("New entry: ");
                            String newEntry = scanner.nextLine();

                            blog.setEntry(newEntry);
                        }

                        break;

                    }
                }
            }
        }

        if(userFound && titleFound){
            System.out.println("Blog updated successfully!");
        }
        else if(userFound && !titleFound){
            System.out.println("Blog update cancelled.");
        }
        else{
            System.out.println("User can not be found, unsuccessful.");
        }
    }
/* 
    public void deleteBlogPost(String findTitle){
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            boolean blogFound = false;
            for(User user : users){
                ArrayList<BlogPost> blogs = user.getBlogPosts();

                for(BlogPost blog : blogs){
                    if (blog.getTitle().equalsIgnoreCase(findTitle)) {
                        System.out.println("Blog Post found under user: " + user.getName());
                        System.out.println("Title: " + blog.getTitle());
                        System.out.println("Entry: " + blog.getEntry());
                        System.out.println("Would you like to delete this post? (y/n): ");
                        String choice = scanner.nextLine();

                        if(choice.equals("y")){
                            blogs.remove(blog);
                        }
                        else{
                            System.out.println("Deletion cancelled.");
                        }

                        blogFound = true;
                        break;
                        
                    }    
                }
                if (blogFound) { break; }

            }

            if(!blogFound){
                System.out.println("No blog post with the title: " + findTitle + " was found. Please try agian.");
            }

        }
    }
*/
/* 
    public void viewUserIdBlogPost(int findId){
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {

                if(findId == user.getId()){
                    ArrayList<BlogPost> posts = user.getBlogPosts();
                    if(posts.isEmpty()){
                        System.out.println("No posts created...");
                    }
                    else{
                        System.out.println("----Posts----");
                        
                        for(BlogPost blog : posts){
                            System.out.println("- " + blog.getTitle());
                            System.out.println("Entry: " + blog.getEntry());
                        }

                    }
                }
            }
        }
    }
*/

 
    public List<BlogPost> getBlogPosts() {

        ArrayList<BlogPost> allBlogs = new ArrayList<>();
        for (User user : users) {

                
            allBlogs.addAll(user.getBlogPosts());

        }

        return allBlogs;
    }

    
    public List<User> getAllUsers() {
        return users;
    }

/* 
    public void addBlogPost(int userId, BlogPost post) {

        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addBlogPost'");
    }*/

}
