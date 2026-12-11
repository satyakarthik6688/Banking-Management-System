
package com.bank;

public class TestAccount {

    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(
                1003, "Veerendra", 10000, 5.0);

        System.out.println("Account Number: "
                + savings.getAccountNumber());

        System.out.println("Account Holder: "
                + savings.getAccountHolder());

        System.out.println("Balance: "
                + savings.getBalance());

        System.out.println("Interest Rate: "
                + savings.getInterestRate() + "%");

        System.out.println("\n--- Deposit ---");

        savings.deposit(2000);

    }
}
