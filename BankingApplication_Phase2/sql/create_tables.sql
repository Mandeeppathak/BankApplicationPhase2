-- SQL script to create schema for BankingApplication Phase 2 (works with SQLite & MySQL with minor changes)
CREATE TABLE IF NOT EXISTS accounts (
  account_number TEXT PRIMARY KEY,
  holder_name TEXT NOT NULL,
  balance REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS transactions (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  account_number TEXT NOT NULL,
  datetime TEXT NOT NULL,
  type TEXT NOT NULL,
  amount REAL NOT NULL,
  FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
