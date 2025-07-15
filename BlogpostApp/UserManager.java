import java.util.ArrayList;
import java.util.Scanner;


public class UserManager{

    public static ArrayList<User> users = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    //Constructor
    public UserManager(){
       
    }

    public void addUser(int id, String name) {
        users.add(new User(id, name));
        System.out.println("User added successfully.");
    }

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

    public void modifyUsers(int findId) {
        
        boolean userFound = false;
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {
                if(findId == user.getId()){

                    System.out.println("User Found!");
                    System.out.println("ID: " + user.getId() + "\nCurrent Name: " + user.getName());

                    System.out.print("New Name: ");
                    String newName = scanner.nextLine();

                    user.setName(newName);
                    System.out.println("Name Successfully Changed!");

                    userFound = true;
                    break;
                }
            }
        }
        if(!userFound){
            System.out.println("User not found...");
        }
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

    public void addBlogPost(int userId){
        boolean userFound = false;
        for(User user : users){
            if(userId == user.getId()){
                
                System.out.print("Enter the title of your blog: ");
                String title = scanner.nextLine();
                scanner.nextLine();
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
    }

}
