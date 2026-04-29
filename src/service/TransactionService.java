package service;

import model.*;
import java.util.*;

public class TransactionService {
    private List<Transaction> transactions = new ArrayList<>();
    private int txnCounter = 1;

    public synchronized Transaction createTransaction(Account from, Account to, double amount, String type) {
        Transaction txn = new Transaction(txnCounter++, from, to, amount, type);
        txn.execute();
        transactions.add(txn);
        return txn;
    }

    public synchronized Transaction createTransaction(Account from, Account to, double amount, String type, boolean isExternal) {
        Transaction txn = new Transaction(txnCounter++, from, to, amount, type, isExternal);
        txn.execute();
        transactions.add(txn);
        return txn;
    }

    // TO list all the transactions
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    // Get transactions for a specific account
    public List<Transaction> getTransactionsForAccount(int accountNumber) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if ((t.getFromAccount() != null && t.getFromAccount().getAccountNumber() == accountNumber) ||
                (t.getToAccount() != null && t.getToAccount().getAccountNumber() == accountNumber)) {
                result.add(t);
            }
        }
        return result;
    }
}
