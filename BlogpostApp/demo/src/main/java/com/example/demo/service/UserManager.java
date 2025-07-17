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
    public UserManager(){}

    public void addUser(int id, String name) {
        users.add(new User(id, name));
    }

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
    
    //modify blogposts
    public List<BlogPost> modifyBlogPosts(int id, String title, String entry) {
        for (User user : users) {
            if (user.getId() == id) {
                for (BlogPost post : user.getBlogPosts()) {
                    if (post.getTitle().equalsIgnoreCase(title)) {
                        post.setEntry(entry);
                        return user.getBlogPosts();
                    }
                }
            }
        }
        throw new RuntimeException("User or blog post not found");
    }

    //delete blogposts
    public void deleteBlogPost(int id, String title) {
        for (User user : users) {
            if (user.getId() == id) {
                List<BlogPost> posts = user.getBlogPosts();
                for (BlogPost post : posts) {
                    if (post.getTitle().equalsIgnoreCase(title)) {
                        posts.remove(post);
                        return;
                    }
                }
                return;
            }
        }
        throw new RuntimeException("User not found"); //Throws an error if user is not found
    }

    //view users by id
    public User viewUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        throw new RuntimeException("User not found with ID: " + id);
    }
    
    
    //view blogposts by user id
    public List<BlogPost> viewBlogPostsId(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                List<BlogPost> posts = user.getBlogPosts();
                
                return posts;
            }
        }
        throw new RuntimeException("User not found with ID: " + id);

    }

    public void modifyUsers(int id, String newName) {
        
        for (User user : users) {
            if (user.getId() == id) {
                user.setName(newName);
                return;
            }
        }
        throw new RuntimeException("User not found"); //Throws an error if user is not found
        
    }

    public void deleteUser(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                users.remove(user);
                return;
            }
        }
        throw new RuntimeException("User not found"); //Throws an error if user is not found
    }

    public void deleteBlogPost(String title) {
        for (User user : users) {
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

    public void addBlogPost(int userId, BlogPost post) {
        for (User user : users) {
            if (user.getId() == userId) {
                user.addBlogPost(post.getTitle(), post.getEntry());
                return;
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

    // Modify blog post by user ID and title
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

}
