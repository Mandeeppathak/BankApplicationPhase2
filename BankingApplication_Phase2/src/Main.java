package src;

import src.services.*;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    // Use JDBC-backed manager for Phase 2
    private static AccountOperations bankManager = new BankManagerJDBC();

    public static void main(String[] args) {
        System.out.println("===== Welcome to the Banking Application (Phase 2 - JDBC) =====");
        boolean exit = false;

        while (!exit) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Balance");
            System.out.println("5. Show Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> viewBalance();
                case 5 -> showTransactions();
                case 6 -> exit = true;
                default -> System.out.println("Invalid option, please try again.");
            }
        }

        System.out.println("Thank you for using the Banking Application!");
    }

    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        String accNo = bankManager.createAccount(name, balance).getAccountNumber();
        System.out.println("Account created successfully! Account Number: " + accNo);
    }

    private static void depositMoney() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        bankManager.deposit(accNo, amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        bankManager.withdraw(accNo, amount);
    }

    private static void viewBalance() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        bankManager.viewBalance(accNo);
    }

    private static void showTransactions() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        bankManager.showTransactions(accNo);
    }
}
