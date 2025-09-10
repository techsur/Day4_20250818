package com.day4.exceptionhandling.q197;


//BankAccount class that handles withdrawal
class BankAccount {
 private double balance;

 // Constructor to initialize the balance
 public BankAccount(double initialBalance) {
     balance = initialBalance;
 }

 // Method to withdraw money, throws InsufficientFundsException if balance is insufficient
 public void withdraw(double amount) throws InsufficientFundsException {
     // Check if the withdrawal amount is greater than the balance
     if (amount > balance) {
         // Throw custom checked exception if funds are insufficient
         throw new InsufficientFundsException("Insufficient funds. Available balance: " + balance);
     }
     // Deduct the amount from the balance and print the new balance
     balance -= amount;
     System.out.println("Withdrawal successful! Remaining balance: " + balance);
 }
}