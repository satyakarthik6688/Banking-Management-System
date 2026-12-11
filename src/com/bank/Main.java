
package com.bank;

import java.util.List;
import java.util.Scanner;

public class Main {

    // INTEGER INPUT VALIDATION
    public static int readInt(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("Invalid Input! Please enter numbers only.");
                sc.next();
            }
        }
    }

    // DOUBLE INPUT VALIDATION
    public static double readDouble(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            } else {
                System.out.println("Invalid Input! Please enter a valid amount.");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();
        AccountDAO accountDAO = new AccountDAO();

        // LOAD ALL ACCOUNTS FROM DATABASE
        for (Account account : accountDAO.getAllAccounts()) {
            bank.addAccount(account);
        }

        System.out.println("All Database Accounts Loaded Successfully!");

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. Transfer Money");
            System.out.println("7. Search Account");
            System.out.println("8. Exit");
            System.out.println("9. Transaction History");

            choice = readInt(sc, "\nEnter your choice: ");

            switch (choice) {

                // CREATE ACCOUNT
                case 1:

                    int accNo = readInt(sc, "Enter Account Number: ");

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Account Holder Name Cannot Be Empty!");
                        break;
                    }

                    double balance = readDouble(sc, "Enter Initial Balance: ");

                    if (accNo <= 0 || balance < 0) {
                        System.out.println("Invalid Account Details!");
                        break;
                    }

                    if (bank.findAccount(accNo) != null
                            || accountDAO.accountExists(accNo)) {

                        System.out.println("Account Number Already Exists!");
                        break;
                    }

                    Account account = new Account(accNo, name, balance);

                    if (accountDAO.insertAccount(account)) {

                        bank.addAccount(account);

                        System.out.println("Account Created Successfully!");

                    } else {

                        System.out.println("Account Creation Failed!");
                    }

                    break;

                // DEPOSIT MONEY
                case 2:

                    accNo = readInt(sc, "Enter Account Number: ");

                    Account depositAcc = bank.findAccount(accNo);

                    if (depositAcc != null) {

                        double amount = readDouble(sc, "Enter Deposit Amount: ");

                        if (amount <= 0) {
                            System.out.println("Invalid Deposit Amount!");
                            break;
                        }

                        if (accountDAO.depositMoney(accNo, amount)) {

                            depositAcc.deposit(amount);

                            System.out.println("Deposit Successful!");
                            System.out.println("Updated Balance: "
                                    + depositAcc.getBalance());

                        } else {

                            System.out.println("Database Deposit Failed!");
                        }

                    } else {

                        System.out.println("Account Not Found!");
                    }

                    break;

                // WITHDRAW MONEY
                case 3:

                    accNo = readInt(sc, "Enter Account Number: ");

                    Account withdrawAcc = bank.findAccount(accNo);

                    if (withdrawAcc != null) {

                        double amount = readDouble(sc, "Enter Withdraw Amount: ");

                        if (amount <= 0) {
                            System.out.println("Invalid Withdraw Amount!");
                            break;
                        }

                        if (amount > withdrawAcc.getBalance()) {
                            System.out.println("Insufficient Balance!");
                            break;
                        }

                        if (accountDAO.withdrawMoney(accNo, amount)) {

                            withdrawAcc.withdraw(amount);

                            System.out.println("Withdrawal Successful!");
                            System.out.println("Updated Balance: "
                                    + withdrawAcc.getBalance());

                        } else {

                            System.out.println("Database Withdrawal Failed!");
                        }

                    } else {

                        System.out.println("Account Not Found!");
                    }

                    break;

                // CHECK BALANCE
                case 4:

                    accNo = readInt(sc, "Enter Account Number: ");

                    Account checkAcc = bank.findAccount(accNo);

                    if (checkAcc != null) {

                        System.out.println("Account Holder: "
                                + checkAcc.getAccountHolder());

                        System.out.println("Balance: "
                                + checkAcc.getBalance());

                    } else {

                        System.out.println("Account Not Found!");
                    }

                    break;

                // ACCOUNT DETAILS
                case 5:

                    bank.displayAccounts();

                    break;

                // TRANSFER MONEY
                case 6:

                    int senderAcc = readInt(sc, "Enter Sender Account Number: ");

                    int receiverAcc = readInt(sc, "Enter Receiver Account Number: ");

                    double transferAmount = readDouble(sc, "Enter Transfer Amount: ");

                    Account sender = bank.findAccount(senderAcc);

                    Account receiver = bank.findAccount(receiverAcc);

                    if (sender == null || receiver == null) {

                        System.out.println("Account Not Found!");

                    } else if (senderAcc == receiverAcc) {

                        System.out.println("Cannot Transfer to Same Account!");

                    } else if (transferAmount <= 0) {

                        System.out.println("Invalid Transfer Amount!");

                    } else if (sender.getBalance() < transferAmount) {

                        System.out.println("Insufficient Balance!");

                    } else {

                        if (accountDAO.transferMoney(
                                senderAcc,
                                receiverAcc,
                                transferAmount)) {

                            sender.withdraw(transferAmount);
                            receiver.deposit(transferAmount);

                            System.out.println("Money Transferred Successfully!");

                            System.out.println("Sender Remaining Balance: "
                                    + sender.getBalance());

                            System.out.println("Receiver Updated Balance: "
                                    + receiver.getBalance());

                        } else {

                            System.out.println("Money Transfer Failed!");
                        }
                    }

                    break;

                // SEARCH ACCOUNT
                case 7:

                    int searchAcc = readInt(sc, "Enter Account Number to Search: ");

                    Account foundAccount = bank.findAccount(searchAcc);

                    if (foundAccount != null) {

                        System.out.println("\n========== ACCOUNT FOUND ==========");

                        System.out.println("Account Number: "
                                + foundAccount.getAccountNumber());

                        System.out.println("Account Holder: "
                                + foundAccount.getAccountHolder());

                        System.out.println("Balance: "
                                + foundAccount.getBalance());

                        System.out.println("===================================");

                    } else {

                        System.out.println("Account Not Found!");
                    }

                    break;

                // EXIT
                case 8:

                    System.out.println("Thank You for Using Bank Application!");

                    break;

                // TRANSACTION HISTORY
                case 9:

                    int historyAcc = readInt(sc,
                            "Enter Account Number: ");

                    if (!accountDAO.accountExists(historyAcc)) {

                        System.out.println("Account Not Found!");
                        break;
                    }

                    List<Transaction> transactions =
                            accountDAO.getTransactions(historyAcc);

                    System.out.println("\n========== TRANSACTION HISTORY ==========");

                    if (transactions.isEmpty()) {

                        System.out.println("No Transactions Found!");

                    } else {

                        for (Transaction transaction : transactions) {

                            System.out.println("--------------------------------------");

                            System.out.println("Transaction ID: "
                                    + transaction.getTransactionId());

                            System.out.println("Account Number: "
                                    + transaction.getAccountNumber());

                            System.out.println("Transaction Type: "
                                    + transaction.getTransactionType());

                            System.out.println("Amount: Rs. "
                                    + transaction.getAmount());

                            System.out.println("Date: "
                                    + transaction.getTransactionDate());

                            System.out.println("Description: "
                                    + transaction.getDescription());
                        }
                    }

                    System.out.println("========================================");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
