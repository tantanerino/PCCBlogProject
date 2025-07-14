import java.util.Scanner;
import java.util.ArrayList;


class User{
    private Scanner scanner;
    private ArrayList<User> users = new ArrayList<>();
    private int id;
    private String name;

    public User(int id, String name){
        this.id = id;
        this.name = name;
    }
    
    // Getter methods
    public int getId() { return id; }
    public String getName() { return name; }

    public void addUser(){
        System.out.print("Enter your ID (####): ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        users.add(new User(id, name));
    }

    public void viewUser(){
            //Viewing user
    }

    public void modifyUser(){
            //Modify user
    }

    public void deleteUser(){

    }

}

public class main{
    public static Scanner scanner = new Scanner(System.in);
    public static User user = new User(scanner);
    public static void main(String[] args){
        
        int choice;
        boolean isRunning = true;

        
        while(isRunning){
            System.out.println("\n=== Blog Manager ===");
            System.out.println("1. Add User");
            System.out.println("2. View All Users");
            System.out.println("3. Modify User");
            System.out.println("4. Delete User");
            System.out.println("5. Add Blog Post");
            System.out.println("6. View All Blog Posts");
            System.out.println("7. Modify Blog Post");
            System.out.println("8. Delete Blog Post");
            System.out.println("9. View Blog Posts by User ID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
        }
        switch(choice){
            case 1: user.addUser();
        }
        
    }

}