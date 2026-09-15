package user;

import java.util.ArrayList;
import java.util.Scanner;

public class UserService {

    private ArrayList<User> users;
    private int nextUserId;
    private Scanner scanner;

    public UserService(Scanner scanner) {
        users = new ArrayList<>();
        nextUserId = 1;
        this.scanner = scanner;
    }

    // Register a new user
    public void registerUser() {

        System.out.println("\n========== USER REGISTRATION ==========");

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return;
        }

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        if (!isValidPhone(phone)) {
            System.out.println("Phone number must contain exactly 10 digits.");
            return;
        }

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        if (usernameExists(username)) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (password.length() < 6) {
            System.out.println("Password must contain at least 6 characters.");
            return;
        }

        User newUser = new User(
                nextUserId,
                name,
                email,
                phone,
                username,
                password
        );

        users.add(newUser);
        nextUserId++;

        System.out.println("\nRegistration successful!");
        System.out.println("Your User ID is: " + newUser.getUserId());
    }

    // Login existing user
    public User loginUser() {

        System.out.println("\n========== USER LOGIN ==========");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, " + user.getName() + "!");

                return user;
            }
        }

        System.out.println("Invalid username or password.");
        return null;
    }

    // Check whether username already exists
    private boolean usernameExists(String username) {

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }

        return false;
    }

    // Validate email
    private boolean isValidEmail(String email) {

        return email.contains("@")
                && email.contains(".");
    }

    // Validate phone number
    private boolean isValidPhone(String phone) {

        return phone.matches("\\d{10}");
    }

    // View user profile
    public void viewProfile(User user) {

        if (user != null) {
            user.displayProfile();
        }
    }

    // Update user profile
    public void updateProfile(User user) {

        if (user == null) {
            return;
        }

        System.out.println("\n========== UPDATE PROFILE ==========");

        System.out.print("Enter new name: ");
        String name = scanner.nextLine();

        if (!name.trim().isEmpty()) {
            user.setName(name);
        }

        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        if (isValidEmail(email)) {
            user.setEmail(email);
        } else {
            System.out.println("Invalid email. Old email retained.");
        }

        System.out.print("Enter new phone: ");
        String phone = scanner.nextLine();

        if (isValidPhone(phone)) {
            user.setPhone(phone);
        } else {
            System.out.println("Invalid phone number. Old phone retained.");
        }

        System.out.print("Enter new password: ");
        String password = scanner.nextLine();

        if (password.length() >= 6) {
            user.setPassword(password);
        } else {
            System.out.println("Password must contain at least 6 characters. Old password retained.");
        }

        System.out.println("\nProfile updated successfully!");
    }
}