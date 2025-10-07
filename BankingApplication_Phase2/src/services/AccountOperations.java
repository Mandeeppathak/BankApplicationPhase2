package src.services;

import src.models.SavingsAccount;

public interface AccountOperations {
    SavingsAccount createAccount(String name, double balance);
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
    void viewBalance(String accountNumber);
    void showTransactions(String accountNumber);
}
