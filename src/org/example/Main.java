package org.example;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("gutek", "Korekta1", true);
        User user2 = new User("karol", "Dupa123", false);

        LoginService loginService = new LoginService();

        loginService.login(user1, "gutek", "Korekta1");
        loginService.login(user1, "zlyLogin", "Korekta1");
        loginService.login(user1, "gutek", "zleHaslo");
        loginService.login(user2, "karol", "Dupa123");
    }
}
