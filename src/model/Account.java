package model;

import java.time.LocalDateTime;

public class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private String accountType;
    private String status;
    private int pin;
    private int failedAttempts;
    private LocalDateTime lockUntil;
    private double overdraftLimit;

    public Account(int accountNumber, String holderName, double balance, String accountType, int pin) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.accountType = accountType;
        this.status = "ACTIVE";
        this.pin = pin;
        this.failedAttempts = 0;
        this.lockUntil = null;
        this.overdraftLimit = 0.0;
    }
    // TO deposit the amount
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    // TO withdraw the amount
    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        } else if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Overdraft used. New balance: ₹" + balance);
            return true;
        }
        System.out.println("Insufficient balance. Overdraft not sufficient.");
        return false;
    }
    // TO get balance
    public double getBalance() {
        return balance;
    }
    // TO freeze the account
    public void freeze() {
        status = "FROZEN";
    }

    // Check if account is active
    public boolean isActive() {
        return "ACTIVE".equals(status);
    }

    // Set overdraft limit
    public void setOverdraftLimit(double limit) {
        this.overdraftLimit = limit;
    }
    // to retrieve the account number
    public int getAccountNumber() {
        return accountNumber;
    }

    // Authenticate with PIN
    public boolean authenticate(int enteredPin) {
        if (lockUntil != null && LocalDateTime.now().isBefore(lockUntil)) {
            System.out.println("Account locked due to multiple failed attempts. Try again later.");
            return false;
        }
        if (enteredPin == pin) {
            failedAttempts = 0;
            return true;
        } else {
            failedAttempts++;
            if (failedAttempts >= 3) {
                lockUntil = LocalDateTime.now().plusHours(24);
                System.out.println("Account locked for 24 hours due to 3 wrong PIN attempts.");
            } else {
                System.out.println("Wrong PIN. Attempts left: " + (3 - failedAttempts));
            }
            return false;
        }
    }
}
