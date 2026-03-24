package org.example;

public class LoginService {
    public void login(User user, String enteredUsername, String enteredPassword) {
        if (!user.isActive) {
            System.out.println("User is inactive");
        } else if (!enteredUsername.equals(user.userName)) {
            System.out.println("Invalid username");
        } else if (!enteredPassword.equals(user.password)) {
            System.out.println("Invalid password");
        } else {
            System.out.println("Login successful");
        }
    }
}


