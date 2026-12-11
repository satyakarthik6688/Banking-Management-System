
package com.bank;

import java.util.ArrayList;

public class Bank {

    // Store multiple accounts

    private ArrayList<Account> accounts = new ArrayList<>();

    // Add New Account

    public void addAccount(Account account) {

        accounts.add(account);

        System.out.println("Account Created Successfully!");

    }

    // Search Account

    public Account findAccount(int accountNumber) {

        for (Account acc : accounts) {

            if (acc.getAccountNumber() == accountNumber) {

                return acc;

            }
        }

        return null;
    }

    // Display All Accounts

    public void displayAccounts() {

        if (accounts.isEmpty()) {

            System.out.println("No Accounts Found!");

            return;
        }

        for (Account acc : accounts) {

            System.out.println("Account Number: "
                    + acc.getAccountNumber());

            System.out.println("Account Holder: "
                    + acc.getAccountHolder());

            System.out.println("Balance: "
                    + acc.getBalance());

            System.out.println("----------------------");

        }
    }

    // Transfer Money

    public void transferMoney(int fromAccount,
                              int toAccount,
                              double amount) {

        Account sender = findAccount(fromAccount);

        Account receiver = findAccount(toAccount);

        if (sender == null || receiver == null) {

            System.out.println("Account Not Found!");

        } else if (fromAccount == toAccount) {

            System.out.println("Cannot Transfer to Same Account!");

        } else if (amount <= 0) {

            System.out.println("Invalid Transfer Amount!");

        } else if (sender.getBalance() < amount) {

            System.out.println("Insufficient Balance!");

        } else {

            sender.withdraw(amount);

            receiver.deposit(amount);

            System.out.println("Money Transferred Successfully!");

        }
    }

}
