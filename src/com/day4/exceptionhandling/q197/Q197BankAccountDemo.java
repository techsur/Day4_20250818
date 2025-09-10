package com.day4.exceptionhandling.q197;



public class Q197BankAccountDemo {

    public static void main(String[] args) {
        // Create a bank account with an initial balance of 500
        BankAccount account = new BankAccount(500);

        // Attempt to withdraw more money than the available balance
        try {
            // This will throw an InsufficientFundsException as 600 > 500
            account.withdraw(600);
        } catch (InsufficientFundsException e) {
            // Catch the custom exception and print the message
            System.out.println("Error: " + e.getMessage());
        }

        // Attempt to withdraw within the available balance
        try {
            // This will be successful as 200 <= 500
            account.withdraw(200);
        } catch (InsufficientFundsException e) {
            // This will not be triggered
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Expected output:
// Error: Insufficient funds. Available balance: 500
// Withdrawal successful! Remaining balance: 300