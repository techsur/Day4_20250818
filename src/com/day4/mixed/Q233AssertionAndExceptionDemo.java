package com.day4.mixed;

//233. Write a method that uses assertion for internal invariants and also throws `IllegalArgumentException` 
//for bad public input; demonstrate both behaviors when assertions enabled/disabled.


public class Q233AssertionAndExceptionDemo {

 public static void main(String[] args) {
     // Test with valid input (should pass)
     try {
         System.out.println("Test with valid input:");
         processInput(10);
     } catch (IllegalArgumentException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Test with invalid input (should throw IllegalArgumentException)
     try {
         System.out.println("\nTest with invalid input:");
         processInput(-5); // Invalid input, should throw IllegalArgumentException
     } catch (IllegalArgumentException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Test assertions with valid input (assertions enabled)
     try {
         System.out.println("\nTest assertions with valid input:");
         processInputWithAssertion(10);
     } catch (IllegalArgumentException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Test assertions with invalid input (assertions enabled)
     try {
         System.out.println("\nTest assertions with invalid input:");
         processInputWithAssertion(-5); // Invalid input, should throw IllegalArgumentException
     } catch (IllegalArgumentException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }
 }

 // Method to process input, throwing IllegalArgumentException for invalid input
 public static void processInput(int input) {
     if (input < 0) {
         throw new IllegalArgumentException("Input cannot be negative");
     }
     System.out.println("Input processed: " + input);
 }

 // Method that uses assertions for internal invariants (assertions enabled)
 public static void processInputWithAssertion(int input) {
     // Check internal invariant using assertion
     assert input >= 0 : "Internal invariant failed: input must be non-negative"; // Assertion to check invariant

     // Throw IllegalArgumentException for bad public input (if input is negative)
     if (input < 0) {
         throw new IllegalArgumentException("Input cannot be negative");
     }

     System.out.println("Input processed with assertion: " + input);
 }
}
