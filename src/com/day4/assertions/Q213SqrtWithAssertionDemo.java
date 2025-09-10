package com.day4.assertions;

//213. Write a method `sqrt(int n)` that uses `assert n >= 0 : "n must be non-negative"` 
//and returns `Math.sqrt(n)`; demonstrate behavior when assertions enabled and disabled.


public class Q213SqrtWithAssertionDemo {

 public static void main(String[] args) {
     // Test the sqrt method with both valid and invalid input
     System.out.println("Testing with n = 16:");
     System.out.println("Square root: " + sqrt(16));  // Valid input (should work normally)
     
     System.out.println("Testing with n = -4:");
     System.out.println("Square root: " + sqrt(-4));  // Invalid input (should trigger assertion if enabled)
 }

 // Method to calculate the square root, with an assertion to check if the input is non-negative
 public static double sqrt(int n) {
     // Key Point 1: Assertion to ensure the input 'n' is non-negative
     // This assertion checks if the input 'n' is greater than or equal to 0. If not, it throws an AssertionError.
     // The assertion is active only when assertions are enabled in the JVM with the '-ea' flag.
     // If enabled, the program will stop and show the error message if 'n' is negative.
     assert n >= 0 : "n must be non-negative"; // This will throw AssertionError if n is negative
     
     // Key Point 2: Return the square root of 'n' using Math.sqrt() if 'n' is non-negative
     // The Math.sqrt() method computes the square root of a non-negative number.
     return Math.sqrt(n);  // Return the square root of n
 }
}
