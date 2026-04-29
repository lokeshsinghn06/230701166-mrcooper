package model;

import java.util.*;

public class Customer {
    private int customerId;
    private String name;
    private String phone;
    private List<Account> accounts = new ArrayList<>();

    public Customer(int id, String name, String phone) {
        this.customerId = id;
        this.name = name;
        this.phone = phone;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void viewStatement() {
        System.out.println("Statement for " + name);
    }

    public void authenticate(int pin) {
        System.out.println("Authenticated");
    }

    public List<Account> getAccounts() {
        return accounts;
    }
    // function override
     public int getAccountNumber() {
        return accountNumber;
    }
}
