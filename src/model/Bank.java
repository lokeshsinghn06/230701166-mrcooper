package model;

import java.util.*;

public class Bank {
    private String bankCode;
    private String name;
    private List<Account> accounts = new ArrayList<>();

    public Bank(String code, String name) {
        this.bankCode = code;
        this.name = name;
    }

    public void createAccount(Account acc) {
        accounts.add(acc);
    }

    public void closeAccount(Account acc) {
        accounts.remove(acc);
    }

    public void calculateInterest() {
        System.out.println("Interest calculated");
    }
}
