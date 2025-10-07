package src.models;

import java.time.LocalDateTime;

public class Transaction {
    private LocalDateTime dateTime;
    private String type;
    private double amount;

    public Transaction(LocalDateTime dateTime, String type, double amount) {
        this.dateTime = dateTime;
        this.type = type;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return dateTime + " | " + type + " | Rs." + amount;
    }
}
