import exception.InsufficientBalanceException;
import exception.InvalidAccountException;
import model.Customer;
import service.BankingService;
import thread.InterestThread;
import util.InputValidator;
import util.Menu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BankingService bankingService = new BankingService();

        while (true) {

            Menu.displayMenu();

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Choice.");
                continue;
            }

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name : ");
                        String name = InputValidator.readName(scanner);

                        System.out.print("Enter Email : ");
                        String email = InputValidator.readEmail(scanner);

                        System.out.print("Enter Phone : ");
                        String phone = InputValidator.readPhone(scanner);

                        System.out.print("Enter Address : ");
                        String address = scanner.nextLine();

                        Customer customer =
                                new Customer(name, email, phone, address);

                        bankingService.createCustomer(customer);

                        break;

                    case 2:

                        System.out.print("Enter Customer ID : ");
                        int customerId =
                                InputValidator.readCustomerId(scanner);

                        System.out.print("Enter Account Type (Savings/Current) : ");
                        String accountType =
                                InputValidator.readAccountType(scanner);

                        System.out.print("Enter Opening Balance : ");
                        double openingBalance =
                                InputValidator.readAmount(scanner);

                        bankingService.createAccount(
                                customerId,
                                accountType,
                                openingBalance);

                        break;

                    case 3:

                        System.out.print("Enter Account Number : ");
                        long depositAccount =
                                InputValidator.readAccountNumber(scanner);

                        System.out.print("Enter Deposit Amount : ");
                        double depositAmount =
                                InputValidator.readAmount(scanner);

                        bankingService.deposit(
                                depositAccount,
                                depositAmount);

                        break;

                    case 4:

                        System.out.print("Enter Account Number : ");
                        long withdrawAccount =
                                InputValidator.readAccountNumber(scanner);

                        System.out.print("Enter Withdrawal Amount : ");
                        double withdrawAmount =
                                InputValidator.readAmount(scanner);

                        bankingService.withdraw(
                                withdrawAccount,
                                withdrawAmount);

                        break;

                    case 5:

                        System.out.print("From Account : ");
                        long from =
                                InputValidator.readAccountNumber(scanner);

                        System.out.print("To Account : ");
                        long to =
                                InputValidator.readAccountNumber(scanner);

                        System.out.print("Amount : ");
                        double transferAmount =
                                InputValidator.readAmount(scanner);

                        bankingService.transferFunds(
                                from,
                                to,
                                transferAmount);

                        break;

                    case 6:

                        System.out.print("Enter Account Number : ");
                        long balanceAccount =
                                InputValidator.readAccountNumber(scanner);

                        double balance =
                                bankingService.checkBalance(balanceAccount);

                        System.out.println("Current Balance : " + balance);

                        break;

                    case 7:

                        System.out.print("Enter Account Number : ");
                        long account =
                                InputValidator.readAccountNumber(scanner);

                        bankingService.displayAccount(account);

                        break;

                    case 8:

                        System.out.print("Enter Account Number : ");
                        long transactionAccount =
                                InputValidator.readAccountNumber(scanner);

                        bankingService.displayTransactionHistory(
                                transactionAccount);

                        break;

                    case 9:

                        bankingService.displayAllCustomers();

                        break;

                    case 10:

                        System.out.print("Enter Customer ID : ");
                        int updateId =
                                InputValidator.readCustomerId(scanner);

                        System.out.print("Enter Name : ");
                        String updateName =
                                InputValidator.readName(scanner);

                        System.out.print("Enter Email : ");
                        String updateEmail =
                                InputValidator.readEmail(scanner);

                        System.out.print("Enter Phone : ");
                        String updatePhone =
                                InputValidator.readPhone(scanner);

                        System.out.print("Enter Address : ");
                        String updateAddress =
                                scanner.nextLine();

                        Customer updatedCustomer =
                                new Customer(
                                        updateId,
                                        updateName,
                                        updateEmail,
                                        updatePhone,
                                        updateAddress);

                        bankingService.updateCustomer(updatedCustomer);

                        break;

                    case 11:

                        System.out.print("Enter Customer ID : ");

                        int deleteId =
                                InputValidator.readCustomerId(scanner);

                        bankingService.deleteCustomer(deleteId);

                        break;

                    case 12:

                        System.out.print("Enter Account Number : ");

                        long interestAccount =
                                InputValidator.readAccountNumber(scanner);

                        System.out.print("Enter Interest Rate : ");

                        double rate =
                                InputValidator.readAmount(scanner);

                        InterestThread thread =
                                new InterestThread(
                                        interestAccount,
                                        rate);

                        thread.start();

                        thread.join();

                        break;

                    case 13:

                        System.out.println("Thank You!");

                        scanner.close();

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice.");
                }

            } catch (InvalidAccountException e) {

                System.out.println(e.getMessage());

            } catch (InsufficientBalanceException e) {

                System.out.println(e.getMessage());

            } catch (Exception e) {

                e.printStackTrace();
            }

        }

    }

}