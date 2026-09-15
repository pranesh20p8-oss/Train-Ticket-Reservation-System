import java.util.Scanner;
import user.User;
import user.UserService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService(scanner);

        User loggedInUser = null;
        boolean running = true;

        while (running) {

            if (loggedInUser == null) {

                System.out.println("\n=================================");
                System.out.println(" TRAIN TICKET RESERVATION SYSTEM");
                System.out.println("=================================");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                String choice = scanner.nextLine();

                switch (choice) {

                    case "1":
                        userService.registerUser();
                        break;

                    case "2":
                        loggedInUser = userService.loginUser();
                        break;

                    case "3":
                        running = false;
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } else {

                System.out.println("\n========== USER DASHBOARD ==========");
                System.out.println("Welcome, " + loggedInUser.getName());
                System.out.println("1. View Profile");
                System.out.println("2. Update Profile");
                System.out.println("3. Logout");
                System.out.print("Enter your choice: ");

                String choice = scanner.nextLine();

                switch (choice) {

                    case "1":
                        userService.viewProfile(loggedInUser);
                        break;

                    case "2":
                        userService.updateProfile(loggedInUser);
                        break;

                    case "3":
                        loggedInUser = null;
                        System.out.println("Logged out successfully.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        scanner.close();
    }
}