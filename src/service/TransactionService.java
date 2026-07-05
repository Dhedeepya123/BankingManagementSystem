package service;

import dao.TransactionDAO;
import model.Transaction;

import java.util.List;

public class TransactionService {

    private TransactionDAO transactionDAO;

    public TransactionService() {

        transactionDAO = new TransactionDAO();
    }

    public List<Transaction> getTransactionHistory(long accountNumber) {

        return transactionDAO.getTransactionHistory(accountNumber);
    }

    public void printTransactionHistory(long accountNumber) {

        List<Transaction> transactions =
                transactionDAO.getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {

            System.out.println("\nNo Transactions Found.");

            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction transaction : transactions) {

            System.out.println("---------------------------------------");
            System.out.println("Transaction ID : "
                    + transaction.getTransactionId());

            System.out.println("Account Number : "
                    + transaction.getAccountNumber());

            System.out.println("Type           : "
                    + transaction.getTransactionType());

            System.out.println("Amount         : "
                    + transaction.getAmount());

            System.out.println("Date           : "
                    + transaction.getTransactionDate());
        }

        System.out.println("---------------------------------------");
    }
}