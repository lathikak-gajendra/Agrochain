package utils;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]+");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }

    public static boolean isValidQuantity(int quantity) {
        return quantity > 0;
    }

    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    public static boolean isValidCapacity(int capacity) {
        return capacity > 0;
    }

    public static boolean isValidUsername(String username) {
        return username != null && username.length() >= 4;
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 4;
    }
}