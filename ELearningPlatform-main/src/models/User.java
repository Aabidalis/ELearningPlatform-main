package models;

public class User {
    protected int userId;
    protected String username;
    protected String password;
    protected String email;
    protected String userType; // "STUDENT" or "INSTRUCTOR"

    public User(int userId, String username, String password, String email, String userType) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.userType = userType;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Getters and setters
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getUserType() { return userType; }
}
