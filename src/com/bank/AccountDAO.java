
package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    // CHECK ACCOUNT EXISTS
    public boolean accountExists(int accountNumber) {

        String sql = "SELECT account_number FROM accounts WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // CREATE ACCOUNT
    public boolean insertAccount(Account account) {

        String sql = "INSERT INTO accounts (account_number, account_holder, balance) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, account.getAccountNumber());
            ps.setString(2, account.getAccountHolder());
            ps.setDouble(3, account.getBalance());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET ALL ACCOUNTS
    public List<Account> getAllAccounts() {

        List<Account> accounts = new ArrayList<>();

        String sql = "SELECT * FROM accounts";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Account account = new Account(
                    rs.getInt("account_number"),
                    rs.getString("account_holder"),
                    rs.getDouble("balance")
                );

                accounts.add(account);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return accounts;
    }

    // INSERT TRANSACTION RECORD
    private void insertTransaction(Connection con, int accountNumber,
            String type, double amount, String description) throws Exception {

        String sql = "INSERT INTO transactions "
                + "(account_number, transaction_type, amount, description) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setString(4, description);

            ps.executeUpdate();
        }
    }

    // DEPOSIT MONEY
    public boolean depositMoney(int accountNumber, double amount) {

        if (amount <= 0) {
            return false;
        }

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, amount);
                ps.setInt(2, accountNumber);

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    con.rollback();
                    return false;
                }
            }

            insertTransaction(con, accountNumber, "DEPOSIT",
                    amount, "Money deposited");

            con.commit();

            System.out.println("Deposit Saved in Database Successfully!");

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // WITHDRAW MONEY
    public boolean withdrawMoney(int accountNumber, double amount) {

        if (amount <= 0) {
            return false;
        }

        String sql = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_number = ? AND balance >= ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, amount);
                ps.setInt(2, accountNumber);
                ps.setDouble(3, amount);

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    con.rollback();
                    return false;
                }
            }

            insertTransaction(con, accountNumber, "WITHDRAW",
                    amount, "Money withdrawn");

            con.commit();

            System.out.println("Withdrawal Saved in Database Successfully!");

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // TRANSFER MONEY
    public boolean transferMoney(int fromAccount, int toAccount, double amount) {

        if (amount <= 0 || fromAccount == toAccount) {
            return false;
        }

        String withdrawSQL = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_number = ? AND balance >= ?";

        String depositSQL = "UPDATE accounts SET balance = balance + ? "
                + "WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(withdrawSQL);
                 PreparedStatement ps2 = con.prepareStatement(depositSQL)) {

                // Deduct from sender
                ps1.setDouble(1, amount);
                ps1.setInt(2, fromAccount);
                ps1.setDouble(3, amount);

                int senderRows = ps1.executeUpdate();

                if (senderRows == 0) {
                    con.rollback();
                    return false;
                }

                // Add to receiver
                ps2.setDouble(1, amount);
                ps2.setInt(2, toAccount);

                int receiverRows = ps2.executeUpdate();

                if (receiverRows == 0) {
                    con.rollback();
                    return false;
                }
            }

            // Save sender transaction
            insertTransaction(con, fromAccount, "TRANSFER_SENT",
                    amount, "Money transferred to account " + toAccount);

            // Save receiver transaction
            insertTransaction(con, toAccount, "TRANSFER_RECEIVED",
                    amount, "Money received from account " + fromAccount);

            con.commit();

            System.out.println("Money Transfer Saved in Database Successfully!");

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET TRANSACTION HISTORY
    public List<Transaction> getTransactions(int accountNumber) {

        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions "
                + "WHERE account_number = ? "
                + "ORDER BY transaction_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Transaction transaction = new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getInt("account_number"),
                        rs.getString("transaction_type"),
                        rs.getDouble("amount"),
                        rs.getTimestamp("transaction_date"),
                        rs.getString("description")
                    );

                    transactions.add(transaction);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return transactions;
    }
}
