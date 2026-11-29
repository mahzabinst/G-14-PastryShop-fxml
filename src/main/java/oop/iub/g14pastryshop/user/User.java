package oop.iub.g14pastryshop.user;

import java.io.Serializable;

public class User implements Serializable {
    private String userId;    // {primary} - for me , nabila , rozaic , shifa except maliha
    private String username;  // for Maliha's code
    private String name;
    private String email;
    private String password;
    private String role;

    /// Zero (Required for nabila BranchManager super())
    public User() {
    }

    /// Maliha's 2-argument constructor (for inventory n cashier)
    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    /// Full constructor (For my use cases ceo +customer )
    public User(String userId, String username, String name, String email, String password, String role) {
        this.userId = userId;
        this.username = username; //for maliha
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    ///  all getters
    public String getUserId() {
        return userId;
    }
// for maliha
    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    /// valid setters , only email , password can be changed if needed
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /// Generalized toString() for all 10 user roles
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
