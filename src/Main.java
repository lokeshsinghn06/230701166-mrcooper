
import model.*;
import service.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, Account> accounts = new HashMap<>();
        TransactionService txnService = new TransactionService();

        int accCounter = 1001;
        int choice;

        do {
            System.out.println("\n====== BANK SYSTEM ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Balance");
            System.out.println("6. Mini Statement");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Set PIN: ");
                    int pin = sc.nextInt();

                    Account acc = new Account(accCounter, name, balance, "SAVINGS", pin);
                    acc.setOverdraftLimit(5000); // default overdraft
                    accounts.put(accCounter, acc);

                    System.out.println("✅ Account Created! Acc No: " + accCounter);
                    accCounter++;
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    int depAcc = sc.nextInt();

                    Account depAccount = accounts.get(depAcc);
                    if (depAccount == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    System.out.print("Enter PIN: ");
                    int dPin = sc.nextInt();

                    if (!depAccount.authenticate(dPin)) {
                        break;
                    }

                    System.out.println("Account Balance: ₹" + depAccount.getBalance());

                    System.out.print("Enter Amount: ");
                    double depAmt = sc.nextDouble();

                    Transaction dTxn = txnService.createTransaction(null, depAccount, depAmt, "DEPOSIT");
                    if ("SUCCESS".equals(dTxn.getStatus())) {
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Deposit failed: " + dTxn.getStatus());
                    }
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    int wAcc = sc.nextInt();

                    Account withdrawAcc = accounts.get(wAcc);
                    if (withdrawAcc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    System.out.print("Enter PIN: ");
                    int wPin = sc.nextInt();

                    if (!withdrawAcc.authenticate(wPin)) {
                        System.out.println("Invalid PIN.");
                        break;
                    }

                    System.out.println("Account Balance: ₹" + withdrawAcc.getBalance());
                    System.out.print("Enter Amount: ");
                    double wAmt = sc.nextDouble();

                    Transaction wTxn = new Transaction(0, withdrawAcc, null, wAmt, "WITHDRAW");
                    if (wAmt > 100000) {
                        System.out.print("Large withdrawal requires manager approval. Approve? (y/n): ");
                        sc.nextLine(); // consume newline
                        String approval = sc.nextLine();
                        wTxn.setApproved("y".equalsIgnoreCase(approval));
                    }

                    txnService.createTransaction(withdrawAcc, null, wAmt, "WITHDRAW");
                    if ("SUCCESS".equals(wTxn.getStatus())) {
                        System.out.println("Withdrawal successful.");
                    } else {
                        System.out.println("Withdrawal failed: " + wTxn.getStatus());
                    }
                    break;

                case 4:
                    System.out.print("From Account: ");
                    int from = sc.nextInt();

                    Account fromAcc = accounts.get(from);
                    if (fromAcc == null) {
                        System.out.println("From account not found!");
                        break;
                    }

                    System.out.print("Enter PIN: ");
                    int tPin = sc.nextInt();

                    if (!fromAcc.authenticate(tPin)) {
                        System.out.println("Invalid PIN.");
                        break;
                    }

                    System.out.println("Account Balance: ₹" + fromAcc.getBalance());

                    System.out.print("To Account: ");
                    int to = sc.nextInt();

                    Account toAcc = accounts.get(to);
                    boolean isExternal = (toAcc == null);

                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    if (isExternal) {
                        // Assume external bank
                        toAcc = new Account(to, "External", 0, "EXTERNAL", 0); // dummy
                        System.out.println("Beneficiary not found in our bank. Routing via NEFT/IMPS.");
                    }

                    Transaction tTxn = txnService.createTransaction(fromAcc, toAcc, amt, "TRANSFER", isExternal);
                    if ("SUCCESS".equals(tTxn.getStatus())) {
                        System.out.println("Transfer successful.");
                    } else {
                        System.out.println("Transfer failed: " + tTxn.getStatus());
                    }
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    int balAcc = sc.nextInt();

                    Account balAccount = accounts.get(balAcc);
                    if (balAccount == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    System.out.print("Enter PIN: ");
                    int bPin = sc.nextInt();

                    if (!balAccount.authenticate(bPin)) {
                        System.out.println("Invalid PIN.");
                        break;
                    }

                    System.out.println("Balance: ₹" + balAccount.getBalance());
                    break;

                case 6:
                    System.out.print("Enter Account No: ");
                    int stmtAcc = sc.nextInt();

                    Account stmtAccount = accounts.get(stmtAcc);
                    if (stmtAccount == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    System.out.print("Enter PIN: ");
                    int sPin = sc.nextInt();

                    if (!stmtAccount.authenticate(sPin)) {
                        System.out.println("Invalid PIN.");
                        break;
                    }

                    List<Transaction> accTxns = txnService.getTransactionsForAccount(stmtAcc);
                    MiniStatement ms = new MiniStatement(stmtAcc, accTxns);
                    ms.generate();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);

        sc.close();
    }
}