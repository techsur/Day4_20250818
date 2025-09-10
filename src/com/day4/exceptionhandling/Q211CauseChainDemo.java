package com.day4.exceptionhandling;

//211. Design a chain of causes: throw a custom exception with `new CustomException("msg", causeException)` 
//and in `main` print the full stack trace and the cause chain.


//Custom exception class that extends Exception
class CustomException extends Exception {
 // Constructor to accept message and cause
 public CustomException(String message, Throwable cause) {
     super(message, cause); // Pass message and cause to the superclass (Exception)
 }
}

public class Q211CauseChainDemo {

 public static void main(String[] args) {
     try {
         // Simulate a chain of exceptions
         try {
             // Throw an inner exception (the cause of CustomException)
             throw new IllegalArgumentException("Inner cause: Invalid argument");
         } catch (IllegalArgumentException e) {
             // Throw CustomException with the previous exception as its cause
             throw new CustomException("Custom exception occurred", e);
         }
     } catch (CustomException e) {
         // Print the full stack trace
         e.printStackTrace();
         // Print the cause chain
         System.out.println("Cause chain:");
         Throwable cause = e.getCause();
         while (cause != null) {
             System.out.println("Caused by: " + cause);
             cause = cause.getCause();
         }
     }
 }
}

//Expected output (stack trace will include details about the cause chain):
//Custom exception occurred
//Caused by: java.lang.IllegalArgumentException: Inner cause: Invalid argument
//Caused by: java.lang.Exception: Custom exception occurred
