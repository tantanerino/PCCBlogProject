import java.util.Scanner;


class User{
    private int id;
    private String name;

    public User(int id, String name){
        this.id = id;
        this.name = name;
    }
    
    public void printUser(String header) {
        System.out.println(header);
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
    }
    
    // Getter methods
    public int getId() { return id; }
    public String getName() { return name; }


}

public class main{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        int choice;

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
      
        if(choice == 1){
            System.out.print("Enter your ID (####): ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            User user1 = new User(id, name);
            user1.printUser("User details: ");
        }
    }
}