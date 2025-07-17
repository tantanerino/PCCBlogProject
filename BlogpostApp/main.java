
import java.util.Scanner;

import demo.src.main.java.com.example.demo.service.UserManager;

public class main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        UserManager userManager = new UserManager();
        int choice;
        boolean isRunning = true;
        int findId;
        String findTitle;

        while (isRunning) {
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

            switch (choice) {
                case 1:
                    System.out.print("Enter your ID (####): ");
                    int id = scanner.nextInt();
                    scanner.nextLine();


                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                
                    userManager.addUser(id, name);
                    break;
                case 2:
                    userManager.viewUsers();
                    break;
                case 3:
                    System.out.print("Enter the ID of the user you'd like to find: ");
                    findId = scanner.nextInt();
                    userManager.modifyUsers(findId);
                    break;
                case 4:
                    System.out.println("Enter the ID of the user you'd like to delete");
                    findId = scanner.nextInt();
                    userManager.deleteUser(findId);
                    break;   
                case 5:

                    System.out.print("Enter the ID of the user you'd like to add a blog post to: ");
                    findId = scanner.nextInt();
                    userManager.addBlogPost(findId);
                    break;
                case 6:
                    userManager.viewAllBlogPost();
                    break;

                case 7:
                    System.out.print("Enter the ID of the user you'd like to modify a blogpost of: ");
                    findId = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter title of blogpost you'd like to modify: ");
                    findTitle = scanner.nextLine();

                    userManager.modifyBlogPost(findId, findTitle);
                    break;

                case 8:
                    scanner.nextLine();
                    System.out.print("Enter the title of the blog you'd like to remove: ");
                    findTitle = scanner.nextLine();
                    userManager.deleteBlogPost(findTitle);
                    break;
                case 9: 
                    System.out.print("Enter the ID of the user you'd like to view a blog post of: ");
                    findId = scanner.nextInt();
                    userManager.viewUserIdBlogPost(findId);
                    break;

                case 0:
                    isRunning = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    
}
