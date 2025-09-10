package com.day4.exceptionhandling;

//212. Simulate retry logic: try an operation up to 3 times; on `IOException` retry, else rethrow. 
//Implement using a loop and try-catch.


import java.io.IOException;

public class Q212RetryLogicDemo {

 public static void main(String[] args) {
     // Call the method to simulate the retry logic
     try {
         performOperationWithRetry();
     } catch (IOException e) {
         // If an IOException is still thrown after 3 retries, print the error message
         System.out.println("Operation failed after 3 retries: " + e.getMessage());
     }
 }

 // Method that performs an operation with retry logic
 public static void performOperationWithRetry() throws IOException {
     int retryCount = 0;
     while (retryCount < 3) {
         try {
             System.out.println("Attempting operation, try number: " + (retryCount + 1));
             // Simulate an operation that might throw IOException
             simulateOperation();
             return;  // If operation is successful, exit the method
         } catch (IOException e) {
             retryCount++;
             System.out.println("IOException encountered, retrying... (" + retryCount + " of 3)");
             if (retryCount == 3) {
                 throw e;  // After 3 attempts, rethrow the IOException
             }
         }
     }
 }

 // Simulated operation that throws IOException randomly
 public static void simulateOperation() throws IOException {
     // Randomly throw IOException to simulate failure
     if (Math.random() < 0.5) {
         throw new IOException("Simulated IO error");
     }
     System.out.println("Operation succeeded.");
 }
}

//Expected output (randomized):
//Attempting operation, try number: 1
//IOException encountered, retrying... (1 of 3)
//Attempting operation, try number: 2
//IOException encountered, retrying... (2 of 3)
//Attempting operation, try number: 3
//IOException encountered, retrying... (3 of 3)
//Operation failed after 3 retries: Simulated IO error
