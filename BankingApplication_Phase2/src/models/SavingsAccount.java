package src.models;

import java.time.LocalDateTime;

public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction(LocalDateTime.now(), "CREDIT", amount));
        System.out.println("Successfully deposited Rs." + amount + ". New Balance: Rs." + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if (balance - amount < MIN_BALANCE) {
            System.out.println("Insufficient funds! Minimum balance of Rs." + MIN_BALANCE + " required.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction(java.time.LocalDateTime.now(), "DEBIT", amount));
        System.out.println("Successfully withdrawn Rs." + amount + ". Remaining Balance: Rs." + balance);
    }
}
