package service;

import dao.AccountDAO;
import dao.CustomerDAO;
import dao.TransactionDAO;
import exception.InsufficientBalanceException;
import exception.InvalidAccountException;
import model.Account;
import model.Customer;
import model.Transaction;
import util.AccountGenerator;

import java.util.List;

public class BankingService {

    private CustomerDAO customerDAO;
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;

    public BankingService() {
        customerDAO = new CustomerDAO();
        accountDAO = new AccountDAO();
        transactionDAO = new TransactionDAO();
    }

    // ==========================
    // Customer Operations
    // ==========================

    public void createCustomer(Customer customer) {

        boolean status = customerDAO.addCustomer(customer);

        if (status) {
            System.out.println("\nCustomer Added Successfully.");
        } else {
            System.out.println("\nUnable To Add Customer.");
        }
    }

    public void updateCustomer(Customer customer) {

        boolean status = customerDAO.updateCustomer(customer);

        if (status) {
            System.out.println("\nCustomer Updated Successfully.");
        } else {
            System.out.println("\nCustomer Update Failed.");
        }
    }

    public void deleteCustomer(int customerId) {

        boolean status = customerDAO.deleteCustomer(customerId);

        if (status) {
            System.out.println("\nCustomer Deleted Successfully.");
        } else {
            System.out.println("\nCustomer Not Found.");
        }
    }

    public void displayAllCustomers() {

        List<Customer> customers = customerDAO.getAllCustomers();

        if (customers.isEmpty()) {

            System.out.println("\nNo Customers Found.");

            return;
        }

        System.out.println("\n========= CUSTOMER LIST =========");

        for (Customer customer : customers) {

            System.out.println("-------------------------------");
            System.out.println("Customer ID : " + customer.getCustomerId());
            System.out.println("Name        : " + customer.getName());
            System.out.println("Email       : " + customer.getEmail());
            System.out.println("Phone       : " + customer.getPhone());
            System.out.println("Address     : " + customer.getAddress());
        }

        System.out.println("-------------------------------");
    }

    // ==========================
    // Account Operations
    // ==========================

    public void createAccount(int customerId,
                              String accountType,
                              double openingBalance) {

        Customer customer = customerDAO.getCustomerById(customerId);

        if (customer == null) {

            System.out.println("\nCustomer ID Does Not Exist.");

            return;
        }

        long accountNumber = AccountGenerator.generateAccountNumber();

        Account account = new Account(
                accountNumber,
                customerId,
                accountType,
                openingBalance
        );

        boolean status = accountDAO.createAccount(account);

        if (status) {

            Transaction transaction = new Transaction();

            transaction.setAccountNumber(accountNumber);
            transaction.setTransactionType("Opening Balance");
            transaction.setAmount(openingBalance);

            transactionDAO.addTransaction(transaction);

            System.out.println("\nAccount Created Successfully.");
            System.out.println("Account Number : " + accountNumber);

        } else {

            System.out.println("\nAccount Creation Failed.");
        }
    }

    public Account getAccount(long accountNumber)
            throws InvalidAccountException {

        Account account = accountDAO.getAccount(accountNumber);

        if (account == null) {
            throw new InvalidAccountException("Invalid Account Number.");
        }

        return account;
    }
        public void deposit(long accountNumber, double amount)
            throws InvalidAccountException {

        Account account = getAccount(accountNumber);

        boolean status = accountDAO.deposit(accountNumber, amount);

        if (status) {

            Transaction transaction = new Transaction();

            transaction.setAccountNumber(accountNumber);
            transaction.setTransactionType("Deposit");
            transaction.setAmount(amount);

            transactionDAO.addTransaction(transaction);

            System.out.println("\nAmount Deposited Successfully.");
            System.out.println("Updated Balance : " +
                    accountDAO.getBalance(accountNumber));

        } else {

            System.out.println("\nDeposit Failed.");
        }
    }

    public void withdraw(long accountNumber, double amount)
            throws InvalidAccountException,
            InsufficientBalanceException {

        Account account = getAccount(accountNumber);

        if (account.getBalance() < amount) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance."
            );
        }

        boolean status = accountDAO.withdraw(accountNumber, amount);

        if (status) {

            Transaction transaction = new Transaction();

            transaction.setAccountNumber(accountNumber);
            transaction.setTransactionType("Withdraw");
            transaction.setAmount(amount);

            transactionDAO.addTransaction(transaction);

            System.out.println("\nWithdrawal Successful.");
            System.out.println("Remaining Balance : " +
                    accountDAO.getBalance(accountNumber));

        } else {

            System.out.println("\nWithdrawal Failed.");
        }
    }

    public double checkBalance(long accountNumber)
            throws InvalidAccountException {

        Account account = getAccount(accountNumber);

        return account.getBalance();
    }

    public void transferFunds(long fromAccount,
                              long toAccount,
                              double amount)
            throws InvalidAccountException,
            InsufficientBalanceException {

        Account sender = getAccount(fromAccount);
        Account receiver = getAccount(toAccount);

        if (sender.getBalance() < amount) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance."
            );
        }

        boolean withdrawStatus =
                accountDAO.withdraw(fromAccount, amount);

        boolean depositStatus =
                accountDAO.deposit(toAccount, amount);

        if (withdrawStatus && depositStatus) {

            Transaction debit = new Transaction();

            debit.setAccountNumber(fromAccount);
            debit.setTransactionType("Transfer Sent");
            debit.setAmount(amount);

            transactionDAO.addTransaction(debit);

            Transaction credit = new Transaction();

            credit.setAccountNumber(toAccount);
            credit.setTransactionType("Transfer Received");
            credit.setAmount(amount);

            transactionDAO.addTransaction(credit);

            System.out.println("\nTransfer Successful.");

        } else {

            System.out.println("\nTransfer Failed.");
        }
    }
        public void displayAccount(long accountNumber)
            throws InvalidAccountException {

        Account account = getAccount(accountNumber);

        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Customer ID    : " + account.getCustomerId());
        System.out.println("Account Type   : " + account.getAccountType());
        System.out.println("Balance        : " + account.getBalance());
        System.out.println("=====================================");
    }

    public void displayTransactionHistory(long accountNumber)
            throws InvalidAccountException {

        getAccount(accountNumber);

        List<Transaction> transactions =
                transactionDAO.getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {

            System.out.println("\nNo Transactions Found.");

            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction transaction : transactions) {

            System.out.println("-----------------------------------------");
            System.out.println("Transaction ID : " + transaction.getTransactionId());
            System.out.println("Type           : " + transaction.getTransactionType());
            System.out.println("Amount         : " + transaction.getAmount());
            System.out.println("Date           : " + transaction.getTransactionDate());
        }

        System.out.println("-----------------------------------------");
    }

}