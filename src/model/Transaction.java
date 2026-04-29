//to handle transactions
package model;

import java.time.LocalDateTime;

public class Transaction {
    private int txnId;
    private Account fromAccount;
    private Account toAccount;
    private double amount;
    private String type;
    private LocalDateTime timestamp;
    private String status;
    private boolean isExternal;
    private boolean approved;

    public Transaction(int txnId, Account from, Account to, double amount, String type) {
        this.txnId = txnId;
        this.fromAccount = from;
        this.toAccount = to;
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.status = "PENDING";
        this.isExternal = false;
        this.approved = true;
    }

    public Transaction(int txnId, Account from, Account to, double amount, String type, boolean isExternal) {
        this(txnId, from, to, amount, type);
        this.isExternal = isExternal;
    }

    public void execute() {
        if (!approved) {
            status = "FAILED - NOT APPROVED";
            return;
        }

        if (fromAccount != null && !fromAccount.isActive()) {
            status = "FAILED - ACCOUNT FROZEN";
            return;
        }

        if (toAccount != null && !toAccount.isActive()) {
            status = "FAILED - BENEFICIARY ACCOUNT FROZEN";
            return;
        }

        boolean success = false;

        if (type.equals("DEPOSIT")) {
            if (toAccount != null) {
                toAccount.deposit(amount);
                success = true;
            }
        } else if (type.equals("WITHDRAW")) {
            if (fromAccount != null) {
                success = fromAccount.withdraw(amount);
            }
        } else if (type.equals("TRANSFER")) {
            if (fromAccount != null && toAccount != null) {
                if (fromAccount.withdraw(amount)) {
                    toAccount.deposit(amount);
                    success = true;
                }
            } else {
                status = "FAILED - INVALID ACCOUNT";
            }
        }

        if (success) {
            status = "SUCCESS";
            if (isExternal) {
                System.out.println("External transfer initiated. Processing time: 1-2 hours via NEFT/IMPS.");
            }
            System.out.println("Transaction confirmed. Notification sent.");
        } else {
            status = "FAILED";
        }
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public String getStatus() {
        return status;
    }
    //TO perform rollback
    public void rollback() {
        if ("SUCCESS".equals(status)) {
            if (type.equals("DEPOSIT") && toAccount != null) {
                toAccount.withdraw(amount);
            } else if (type.equals("WITHDRAW") && fromAccount != null) {
                fromAccount.deposit(amount);
            } else if (type.equals("TRANSFER")) {
                if (toAccount != null) toAccount.withdraw(amount);
                if (fromAccount != null) fromAccount.deposit(amount);
            }
            status = "ROLLED BACK";
            System.out.println("Transaction rolled back.");
        }
    }
    //TO get the receipt
    public void getReceipt() {
        System.out.println("Txn ID: " + txnId + " Status: " + status);
    }
}
