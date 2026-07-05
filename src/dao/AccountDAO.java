package dao;

import config.DBConnection;
import model.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public boolean createAccount(Account account) {

        String sql = "INSERT INTO account(account_number, customer_id, account_type, balance) VALUES(?,?,?,?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, account.getAccountNumber());
            statement.setInt(2, account.getCustomerId());
            statement.setString(3, account.getAccountType());
            statement.setDouble(4, account.getBalance());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Account getAccount(long accountNumber) {

        String sql = "SELECT * FROM account WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                Account account = new Account();

                account.setAccountNumber(resultSet.getLong("account_number"));
                account.setCustomerId(resultSet.getInt("customer_id"));
                account.setAccountType(resultSet.getString("account_type"));
                account.setBalance(resultSet.getDouble("balance"));

                return account;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean deposit(long accountNumber, double amount) {

        String sql = "UPDATE account SET balance = balance + ? WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, amount);
            statement.setLong(2, accountNumber);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean withdraw(long accountNumber, double amount) {

        String sql = "UPDATE account SET balance = balance - ? WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, amount);
            statement.setLong(2, accountNumber);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public double getBalance(long accountNumber) {

        String sql = "SELECT balance FROM account WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getDouble("balance");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public boolean updateBalance(long accountNumber, double balance) {

        String sql = "UPDATE account SET balance=? WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, balance);
            statement.setLong(2, accountNumber);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteAccount(long accountNumber) {

        String sql = "DELETE FROM account WHERE account_number=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}