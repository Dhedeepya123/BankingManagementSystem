package dao;

import config.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public boolean addTransaction(Transaction transaction) {

        String sql = "INSERT INTO transaction_history(account_number, transaction_type, amount) VALUES(?,?,?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, transaction.getAccountNumber());
            statement.setString(2, transaction.getTransactionType());
            statement.setDouble(3, transaction.getAmount());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Transaction> getTransactionHistory(long accountNumber) {

        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transaction_history WHERE account_number=? ORDER BY transaction_date DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Transaction transaction = new Transaction();

                transaction.setTransactionId(resultSet.getInt("transaction_id"));
                transaction.setAccountNumber(resultSet.getLong("account_number"));
                transaction.setTransactionType(resultSet.getString("transaction_type"));
                transaction.setAmount(resultSet.getDouble("amount"));
                transaction.setTransactionDate(resultSet.getTimestamp("transaction_date"));

                transactions.add(transaction);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }
}