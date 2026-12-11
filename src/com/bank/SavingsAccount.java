
package com.bank;

public class SavingsAccount extends Account {

    private double interestRate;

    // Constructor

    public SavingsAccount(int accountNumber, String accountHolder,
            double balance, double interestRate) {

        super(accountNumber, accountHolder, balance);

        this.interestRate = interestRate;

    }

    // Getter

    public double getInterestRate() {

        return interestRate;

    }

    // Method Overriding

    @Override
    public void deposit(double amount) {

        System.out.println("Savings Account Deposit");

        super.deposit(amount);

    }

}
