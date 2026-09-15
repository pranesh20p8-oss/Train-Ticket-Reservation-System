package user;

public class User {

    private int userId;
    private String name;
    private String email;
    private String phone;
    private String username;
    private String password;

    public User(int userId, String name, String email,
                String phone, String username, String password) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Display user profile
    public void displayProfile() {
        System.out.println("\n========== USER PROFILE ==========");
        System.out.println("User ID   : " + userId);
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
        System.out.println("Phone     : " + phone);
        System.out.println("Username  : " + username);
        System.out.println("==================================");
    }
}