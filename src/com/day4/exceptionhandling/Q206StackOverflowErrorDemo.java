package com.day4.exceptionhandling;

//206. Write code to demonstrate `StackOverflowError` via deep recursion (wrap call in try-catch **note**: `StackOverflowError` is `Error`, not `Exception`; catch it and print a message).



public class Q206StackOverflowErrorDemo {

 public static void main(String[] args) {
     // Call the recursive method in a try-catch block to catch StackOverflowError
     try {
         recursiveMethod(1);
     } catch (StackOverflowError e) {
         // Catch the StackOverflowError and print a message
         System.out.println("Caught a StackOverflowError: " + e.getMessage());
     }
 }

 // Recursive method to cause a StackOverflowError by calling itself indefinitely
 public static void recursiveMethod(int num) {
     System.out.println("Recursion depth: " + num);
     recursiveMethod(num + 1);  // Call itself indefinitely
 }
}

//Expected output:
//Recursion depth: 1
//Recursion depth: 2
//Recursion depth: 3
//...
//Caught a StackOverflowError: null
