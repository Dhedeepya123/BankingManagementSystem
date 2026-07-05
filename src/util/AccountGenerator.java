package util;

import java.util.Random;

public class AccountGenerator {

    private AccountGenerator() {
    }

    public static long generateAccountNumber() {

        Random random = new Random();

        return 1000000000L + Math.abs(random.nextLong()) % 9000000000L;
    }
}