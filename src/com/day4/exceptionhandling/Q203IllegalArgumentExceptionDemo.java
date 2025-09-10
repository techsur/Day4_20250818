package com.day4.exceptionhandling;


//203. Create a method that throws `IllegalArgumentException` for invalid input and document (via code) how caller should handle it; implement caller that catches it.


public class Q203IllegalArgumentExceptionDemo {

 public static void main(String[] args) {
     // Example of valid input
     String validInput = "Hello World";
     // Example of invalid input
     String invalidInput = "";

     // Call method with valid input
     try {
         validateInput(validInput);  // This should pass without exceptions
     } catch (IllegalArgumentException e) {
         // Caller catches IllegalArgumentException
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Call method with invalid input
     try {
         validateInput(invalidInput);  // This will throw IllegalArgumentException
     } catch (IllegalArgumentException e) {
         // Caller catches IllegalArgumentException
         System.out.println("Caught exception: " + e.getMessage());
     }
 }

 /**
  * This method validates input and throws an IllegalArgumentException if the input is invalid.
  * @param input The input string to be validated.
  * @throws IllegalArgumentException if the input is null or empty.
  */
 public static void validateInput(String input) {
     // If input is null or empty, throw IllegalArgumentException
     if (input == null || input.isEmpty()) {
         throw new IllegalArgumentException("Input cannot be null or empty.");
     }
     // Otherwise, input is valid (could add more validations here)
     System.out.println("Input is valid: " + input);
 }
}

//Expected output:
//Input is valid: Hello World
//Caught exception: Input cannot be null or empty.
