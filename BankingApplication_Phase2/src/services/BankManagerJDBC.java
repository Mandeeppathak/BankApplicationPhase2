package src.services;

import src.models.*;
import src.db.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * JDBC-backed implementation of AccountOperations.
 * Uses a simple accounts + transactions schema (see sql/create_tables.sql).
 *
 * NOTE: This class stores and reads live balances from the accounts table and writes
 *       transaction rows for each credit/debit.
 */
public class BankManagerJDBC implements AccountOperations {

    public BankManagerJDBC() {
        // Ensure tables exist (the SQL script also included separately).
        try (Connection conn = DBConnection.getConnection()) {
            // no-op: getting connection will create file for SQLite
        } catch (SQLException e) {
            System.out.println("DB connection error: " + e.getMessage());
        }
    }

    @Override
    public SavingsAccount createAccount(String name, double balance) {
        String accNo = UUID.randomUUID().toString().substring(0,8);
        String insert = "INSERT INTO accounts(account_number, holder_name, balance) VALUES(?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(insert)) {
            ps.setString(1, accNo);
            ps.setString(2, name);
            ps.setDouble(3, balance);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error creating account: " + e.getMessage());
        }

        // add initial transaction as CREDIT for opening balance
        addTransaction(accNo, "CREDIT", balance);
        return new SavingsAccount(accNo, name, balance);
    }

    @Override
    public void deposit(String accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            double current = getBalance(conn, accountNumber);
            if (Double.isNaN(current)) {
                System.out.println("Account not found!"); return;
            }
            double updated = current + amount;
            try (PreparedStatement ps = conn.prepareStatement("UPDATE accounts SET balance = ? WHERE account_number = ?")) {
                ps.setDouble(1, updated);
                ps.setString(2, accountNumber);
                ps.executeUpdate();
            }
            addTransaction(accountNumber, "CREDIT", amount);
            conn.commit();
            System.out.println("Successfully deposited Rs." + amount + ". New Balance: Rs." + updated);
        } catch (SQLException e) {
            System.out.println("Deposit error: " + e.getMessage());
        }
    }

    @Override
    public void withdraw(String accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero."); return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            double current = getBalance(conn, accountNumber);
            if (Double.isNaN(current)) {
                System.out.println("Account not found!"); return;
            }
            double minBalance = 500;
            if (current - amount < minBalance) {
                System.out.println("Insufficient funds! Minimum balance of Rs." + minBalance + " required."); return;
            }
            double updated = current - amount;
            try (PreparedStatement ps = conn.prepareStatement("UPDATE accounts SET balance = ? WHERE account_number = ?")) {
                ps.setDouble(1, updated);
                ps.setString(2, accountNumber);
                ps.executeUpdate();
            }
            addTransaction(accountNumber, "DEBIT", amount);
            conn.commit();
            System.out.println("Successfully withdrawn Rs." + amount + ". Remaining Balance: Rs." + updated);
        } catch (SQLException e) {
            System.out.println("Withdraw error: " + e.getMessage());
        }
    }

    @Override
    public void viewBalance(String accountNumber) {
        try (Connection conn = DBConnection.getConnection()) {
            double current = getBalance(conn, accountNumber);
            if (Double.isNaN(current)) {
                System.out.println("Account not found!"); return;
            }
            String name = getHolderName(conn, accountNumber);
            System.out.println("Account Holder: " + name);
            System.out.println("Current Balance: Rs." + current);
        } catch (SQLException e) {
            System.out.println("Error reading balance: " + e.getMessage());
        }
    }

    @Override
    public void showTransactions(String accountNumber) {
        String q = "SELECT datetime, type, amount FROM transactions WHERE account_number = ? ORDER BY datetime DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("Transaction History for " + accountNumber + ":");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    String dt = rs.getString("datetime");
                    String type = rs.getString("type");
                    double amt = rs.getDouble("amount");
                    System.out.println(dt + " | " + type + " | Rs." + amt);
                }
                if (!found) System.out.println("No transactions found or account does not exist.");
            }
        } catch (SQLException e) {
            System.out.println("Error fetching transactions: " + e.getMessage());
        }
    }

    // helper to get balance using given connection
    private double getBalance(Connection conn, String accountNumber) throws SQLException {
        String q = "SELECT balance FROM accounts WHERE account_number = ?";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return Double.NaN;
    }

    private String getHolderName(Connection conn, String accountNumber) throws SQLException {
        String q = "SELECT holder_name FROM accounts WHERE account_number = ?";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString(1);
            }
        }
        return "(unknown)";
    }

    private void addTransaction(String accountNumber, String type, double amount) {
        String insert = "INSERT INTO transactions(account_number, datetime, type, amount) VALUES(?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(insert)) {
            ps.setString(1, accountNumber);
            ps.setString(2, LocalDateTime.now().toString());
            ps.setString(3, type);
            ps.setDouble(4, amount);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding transaction: " + e.getMessage());
        }
    }
}
