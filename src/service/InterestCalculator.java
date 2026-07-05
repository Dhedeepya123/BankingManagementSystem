package service;

import dao.AccountDAO;
import exception.InvalidAccountException;
import model.Account;

public class InterestCalculator {

    private AccountDAO accountDAO;

    public InterestCalculator() {
        accountDAO = new AccountDAO();
    }

    public void calculateInterest(long accountNumber, double rate)
            throws InvalidAccountException {

        Account account = accountDAO.getAccount(accountNumber);

        if (account == null) {
            throw new InvalidAccountException("Invalid Account Number.");
        }

        double balance = account.getBalance();

        double interest = (balance * rate) / 100.0;

        double updatedBalance = balance + interest;

        boolean status = accountDAO.updateBalance(accountNumber, updatedBalance);

        if (status) {

            System.out.println("\nInterest Added Successfully.");
            System.out.println("Interest Rate : " + rate + "%");
            System.out.println("Interest      : " + interest);
            System.out.println("New Balance   : " + updatedBalance);

        } else {

            System.out.println("\nUnable To Calculate Interest.");
        }
    }
}