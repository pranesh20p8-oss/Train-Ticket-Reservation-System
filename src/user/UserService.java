package user;

import java.util.ArrayList;
import java.util.Scanner;

public class UserService {

    private ArrayList<User> users;
    private int nextUserId;
    private Scanner scanner;

    // Constructor
    public UserService(Scanner scanner) {
        users = new ArrayList<>();
        nextUserId = 1;
        this.scanner = scanner;
    }

    // ==========================================
    // REGISTER NEW USER
    // ==========================================

    public void registerUser() {

        System.out.println("\n========== USER REGISTRATION ==========");

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return;
        }

        // Check duplicate email
        if (emailExists(email)) {
            System.out.println("Email already registered.");
            return;
        }

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();

        if (!isValidPhone(phone)) {
            System.out.println(
                    "Phone number must contain exactly 10 digits."
            );
            return;
        }

        // Check duplicate phone
        if (phoneExists(phone)) {
            System.out.println("Phone number already registered.");
            return;
        }

        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        // Check duplicate username
        if (usernameExists(username)) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (password.length() < 6) {
            System.out.println(
                    "Password must contain at least 6 characters."
            );
            return;
        }

        // Create new user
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
        System.out.println(
                "Your User ID is: " + newUser.getUserId()
        );
    }

    // ==========================================
    // LOGIN USER
    // ==========================================

    public User loginUser() {

        System.out.println("\n========== USER LOGIN ==========");

        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                System.out.println("\nLogin successful!");
                System.out.println(
                        "Welcome, " + user.getName() + "!"
                );

                return user;
            }
        }

        System.out.println("Invalid username or password.");

        return null;
    }

    // ==========================================
    // CHECK DUPLICATE USERNAME
    // ==========================================

    private boolean usernameExists(String username) {

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }

        return false;
    }

    // ==========================================
    // CHECK DUPLICATE EMAIL
    // ==========================================

    private boolean emailExists(String email) {

        for (User user : users) {

            if (user.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }

        return false;
    }

    // ==========================================
    // CHECK DUPLICATE PHONE
    // ==========================================

    private boolean phoneExists(String phone) {

        for (User user : users) {

            if (user.getPhone().equals(phone)) {
                return true;
            }
        }

        return false;
    }

    // ==========================================
    // EMAIL VALIDATION
    // ==========================================

    private boolean isValidEmail(String email) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }

    // ==========================================
    // PHONE VALIDATION
    // ==========================================

    private boolean isValidPhone(String phone) {

        return phone.matches("\\d{10}");
    }

    // ==========================================
    // VIEW USER PROFILE
    // ==========================================

    public void viewProfile(User user) {

        if (user == null) {
            System.out.println("Please login first.");
            return;
        }

        user.displayProfile();
    }

    // ==========================================
    // UPDATE USER PROFILE
    // ==========================================

    public void updateProfile(User user) {

        if (user == null) {
            System.out.println("Please login first.");
            return;
        }

        System.out.println("\n========== UPDATE PROFILE ==========");

        // Update name
        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();

        if (!name.isEmpty()) {
            user.setName(name);
        }

        // Update email
        System.out.print("Enter new email: ");
        String email = scanner.nextLine().trim();

        if (!email.isEmpty()) {

            if (!isValidEmail(email)) {

                System.out.println(
                        "Invalid email. Old email retained."
                );

            } else if (emailExistsForAnotherUser(email, user)) {

                System.out.println(
                        "Email already used by another user."
                );

            } else {

                user.setEmail(email);
            }
        }

        // Update phone
        System.out.print("Enter new phone: ");
        String phone = scanner.nextLine().trim();

        if (!phone.isEmpty()) {

            if (!isValidPhone(phone)) {

                System.out.println(
                        "Invalid phone number. Old phone retained."
                );

            } else if (phoneExistsForAnotherUser(phone, user)) {

                System.out.println(
                        "Phone number already used by another user."
                );

            } else {

                user.setPhone(phone);
            }
        }

        // Update password
        System.out.print("Enter new password: ");
        String password = scanner.nextLine();

        if (!password.isEmpty()) {

            if (password.length() >= 6) {

                user.setPassword(password);

            } else {

                System.out.println(
                        "Password must contain at least 6 characters."
                );
            }
        }

        System.out.println("\nProfile updated successfully!");
    }

    // ==========================================
    // CHECK EMAIL FOR ANOTHER USER
    // ==========================================

    private boolean emailExistsForAnotherUser(
            String email, User currentUser) {

        for (User user : users) {

            if (user != currentUser
                    && user.getEmail().equalsIgnoreCase(email)) {

                return true;
            }
        }

        return false;
    }

    // ==========================================
    // CHECK PHONE FOR ANOTHER USER
    // ==========================================

    private boolean phoneExistsForAnotherUser(
            String phone, User currentUser) {

        for (User user : users) {

            if (user != currentUser
                    && user.getPhone().equals(phone)) {

                return true;
            }
        }

        return false;
    }
}