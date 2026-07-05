package util;

public class Menu {

    private Menu() {
    }

    public static void displayMenu() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println("      BANKING MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        System.out.println("1. Create Customer");
        System.out.println("2. Create Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Transfer Funds");
        System.out.println("6. Check Balance");
        System.out.println("7. View Account Details");
        System.out.println("8. View Transaction History");
        System.out.println("9. Display All Customers");
        System.out.println("10. Update Customer");
        System.out.println("11. Delete Customer");
        System.out.println("12. Calculate Interest");
        System.out.println("13. Exit");

        System.out.println("==============================================");
        System.out.print("Enter Your Choice : ");
    }
}