package util;

public class Validation {

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public static boolean isValidPhone(String phone) {

        return phone.matches("\\d{10}");
    }
}