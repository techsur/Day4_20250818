package com.day4.assertions;

//216. Write unit-like main that calls a method with bad input while `assert` enabled to show the assertion triggers.


public class Q216AssertionTriggerDemo {

 public static void main(String[] args) {
     // Call the method with bad input (negative value for the number)
     System.out.println("Calling method with bad input (-5) to trigger assertion.");
     try {
         processNumber(-5);  // This will trigger the assertion if assertions are enabled
     } catch (AssertionError e) {
         System.out.println("AssertionError caught: " + e.getMessage());
     }
 }

 // Method to process a number with assertion to check if the number is non-negative
 public static void processNumber(int number) {
     // Key Point: Assert that the number must be non-negative
     assert number >= 0 : "Number must be non-negative";  // This will trigger an assertion if the number is negative

     // Simulating some processing on the valid number
     System.out.println("Processing number: " + number);
 }
}
