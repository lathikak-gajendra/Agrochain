package login;

import java.util.Scanner;

import entity.User;

public class LoginManager {

    private Scanner scanner = new Scanner(System.in);

    private User admin = new User("admin", "admin123");

    private Authentication authentication = new Authentication();

    public boolean login() {

        System.out.println("==================================");
        System.out.println("      AGROCHAIN LOGIN");
        System.out.println("==================================");

        System.out.print("Enter Username : ");
        String username = scanner.nextLine();

        System.out.print("Enter Password : ");
        String password = scanner.nextLine();

        if (!Validation.validateUsername(username)) {
            System.out.println("Invalid Username.");
            return false;
        }

        if (!Validation.validatePassword(password)) {
            System.out.println("Invalid Password.");
            return false;
        }

        boolean status =
                authentication.authenticate(admin, username, password);

        if (status) {
            System.out.println("\nLogin Successful.");
            return true;
        } else {
            System.out.println("\nInvalid Username or Password.");
            return false;
        }
    }
}