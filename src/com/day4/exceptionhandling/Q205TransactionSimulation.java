package com.day4.exceptionhandling;

//205. Build a small transaction simulation where you use `try { update(); } catch(Exception e) { rollback(); } finally { closeResources(); }` 
//— implement `update`, `rollback`, `closeResources` as print statements and simulate an exception in `update`.



public class Q205TransactionSimulation {

 public static void main(String[] args) {
     // Simulating a transaction process
     try {
         update();  // Simulate the update process, which will throw an exception
     } catch (Exception e) {
         // Handle exception and perform rollback
         rollback();
     } finally {
         // Always close resources, whether the transaction succeeds or fails
         closeResources();
     }
 }

 // Simulate the update operation that throws an exception
 public static void update() throws Exception {
     System.out.println("Starting update operation...");
     // Simulating an exception during the update process
     throw new Exception("Error during update operation. Simulating failure.");
 }

 // Simulate the rollback operation in case of failure
 public static void rollback() {
     System.out.println("Rolling back transaction due to error...");
 }

 // Simulate closing of resources
 public static void closeResources() {
     System.out.println("Closing resources...");
 }
}

//Expected output:
//Starting update operation...
//Rolling back transaction due to error...
//Closing resources...
