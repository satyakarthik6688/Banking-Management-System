
package com.bank;

public class Account {

    // 1. Variables

    private int accountNumber;
    private String accountHolder;
    private double balance;

    // 2. Constructor

    public Account(int accountNumber, String accountHolder, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;

    }

    // 3. Getter Methods

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // 4. Deposit Method

    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            System.out.println("Deposit Successful!");

            System.out.println("Current Balance: " + balance);

        } else {

            System.out.println("Invalid Deposit Amount!");

        }
    }

    // 5. Withdraw Method

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Withdrawal Amount!");

        } else if (amount > balance) {

            System.out.println("Insufficient Balance!");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawal Successful!");

            System.out.println("Remaining Balance: " + balance);

        }
    }

}
