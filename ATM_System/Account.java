package ATM_System;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Account {
    private String accountNumber;
    private int pin;
    private double balance;

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Account(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        logTransaction("Account created with balance: Shs. " + balance);
    }

    public boolean validatePin(int inputPin) {
        return this.pin == inputPin;
    }

    public double getBalance() {
        logTransaction("Checked balance: Shs. " + balance);
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logTransaction("Deposited: Shs. " + amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            logTransaction("Withdrew: Shs. " + amount);
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    //  Save transaction with timestamp to file
    private void logTransaction(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String record = timestamp + " | " + message;

        String fileName = "transactions_" + accountNumber + ".txt";

        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(record + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error saving transaction history.");
        }
    }

    public void printTransactionHistory() {
    String fileName = "transactions_" + accountNumber + ".txt";
    System.out.println("\n--- Transaction History ---");

    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
    } catch (IOException e) {
        System.out.println("No transaction history found.");
    }
}

}
