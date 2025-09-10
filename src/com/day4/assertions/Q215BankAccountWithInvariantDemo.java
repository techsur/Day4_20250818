package com.day4.assertions;

//215. Create a class representing an invariant (e.g., balance >= 0) 
//and use `assert` in critical mutator methods to check invariants.


public class Q215BankAccountWithInvariantDemo {

 public static void main(String[] args) {
     // Create a BankAccount object
     BankAccount account = new BankAccount(100);

     // Test deposit operation
     account.deposit(50);
     System.out.println("Balance after deposit: " + account.getBalance());

     // Test withdrawal operation
     account.withdraw(30);
     System.out.println("Balance after withdrawal: " + account.getBalance());

     // Test withdrawal that would cause negative balance (should trigger assertion if enabled)
     account.withdraw(200);  // This should trigger an assertion if assertions are enabled
 }

 // BankAccount class with invariant (balance >= 0)
 static class BankAccount {
     private double balance;

     // Constructor
     public BankAccount(double initialBalance) {
         assert initialBalance >= 0 : "Initial balance must be >= 0";  // Invariant check
         this.balance = initialBalance;
     }

     // Deposit method (mutator)
     public void deposit(double amount) {
         assert amount > 0 : "Deposit amount must be positive";  // Invariant check
         balance += amount;
         assert balance >= 0 : "Balance must be >= 0 after deposit";  // Invariant check
     }

     // Withdraw method (mutator)
     public void withdraw(double amount) {
         assert amount > 0 : "Withdrawal amount must be positive";  // Invariant check
         balance -= amount;
         assert balance >= 0 : "Balance must be >= 0 after withdrawal";  // Invariant check
     }

     // Getter for balance
     public double getBalance() {
         return balance;
     }
 }
}
