package util;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {

    private InputValidator() {
    }

    public static String readName(Scanner scanner) {

        while (true) {

            String name = scanner.nextLine().trim();

            if (name.matches("[a-zA-Z ]{3,50}")) {
                return name;
            }

            System.out.print("Invalid Name. Enter Again: ");
        }
    }

    public static String readEmail(Scanner scanner) {

        while (true) {

            String email = scanner.nextLine().trim();

            if (Pattern.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
                    email)) {

                return email;
            }

            System.out.print("Invalid Email. Enter Again: ");
        }
    }

    public static String readPhone(Scanner scanner) {

        while (true) {

            String phone = scanner.nextLine().trim();

            if (phone.matches("[0-9]{10}")) {
                return phone;
            }

            System.out.print("Invalid Phone Number. Enter Again: ");
        }
    }

    public static double readAmount(Scanner scanner) {

        while (true) {

            try {

                double amount =
                        Double.parseDouble(scanner.nextLine());

                if (amount > 0) {
                    return amount;
                }

            } catch (NumberFormatException e) {
            }

            System.out.print("Invalid Amount. Enter Again: ");
        }
    }

    public static int readCustomerId(Scanner scanner) {

        while (true) {

            try {

                int id =
                        Integer.parseInt(scanner.nextLine());

                if (id > 0) {
                    return id;
                }

            } catch (NumberFormatException e) {
            }

            System.out.print("Invalid Customer ID. Enter Again: ");
        }
    }

    public static long readAccountNumber(Scanner scanner) {

        while (true) {

            try {

                long account =
                        Long.parseLong(scanner.nextLine());

                if (account > 0) {
                    return account;
                }

            } catch (NumberFormatException e) {
            }

            System.out.print("Invalid Account Number. Enter Again: ");
        }
    }

    public static String readAccountType(Scanner scanner) {

        while (true) {

            String type = scanner.nextLine().trim();

            if (type.equalsIgnoreCase("Savings")
                    || type.equalsIgnoreCase("Current")) {

                return type;
            }

            System.out.print("Enter Savings or Current: ");
        }
    }
}