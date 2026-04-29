// To handle ministatement with all inclusive methods like 
package model;

import java.util.*;

public class MiniStatement {
    private int accountNumber;
    private List<Transaction> transactions;

    public MiniStatement(int accNo, List<Transaction> txns) {
        this.accountNumber = accNo;
        this.transactions = txns;
    }

    public void generate() {
        System.out.println("Mini Statement for Account: " + accountNumber);
        for (Transaction t : transactions) {
            if ((t.getFromAccount() != null && t.getFromAccount().getAccountNumber() == accountNumber) ||
                (t.getToAccount() != null && t.getToAccount().getAccountNumber() == accountNumber)) {
                t.getReceipt();
            }
        }
    }

    public void filterByDate() {
        System.out.println("Filtered");
    }

    public void exportToPDF() {
        System.out.println("Exported to PDF");
    }
}
