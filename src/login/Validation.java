package login;

public class Validation {

    public static boolean validateUsername(String username) {

        return username != null &&
               !username.trim().isEmpty() &&
               username.length() >= 4;
    }

    public static boolean validatePassword(String password) {

        return password != null &&
               !password.trim().isEmpty() &&
               password.length() >= 4;
    }
}