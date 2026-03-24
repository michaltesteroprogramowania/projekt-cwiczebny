package org.example;

public class User {
    String userName;
    String password;
    boolean isActive;

    public User(String userName, String password, boolean isActive) {
        this.userName = userName;
        this.password = password;
        this.isActive = isActive;
    }

    public void displayUserInfo() {
        System.out.println("Username: " + userName + ", Password: " + password + ", Active: " + isActive);
    }

    boolean hasValidPassword() {
        return password != null && password.length() >= 8;
    }
}

