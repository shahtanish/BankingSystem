package util;

public class AccountGenerator {

    private static int accountNumber = 1001;

    public static int generateAccountNumber() {
        return accountNumber++;
    }

}