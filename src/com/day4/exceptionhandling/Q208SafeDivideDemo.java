package com.day4.exceptionhandling;

//208. Implement a `safeDivide(int a, int b)` that throws `ArithmeticException` on divide-by-zero; 
//call it in a loop with random inputs and handle exceptions gracefully.



import java.util.Random;

public class Q208SafeDivideDemo {

 public static void main(String[] args) {
     // Random number generator
     Random random = new Random();
     
     // Run the loop 10 times to simulate random division
     for (int i = 0; i < 10; i++) {
         int a = random.nextInt(100);  // Random number between 0 and 99
         int b = random.nextInt(10);   // Random number between 0 and 9
         
         System.out.println("Attempting to divide " + a + " by " + b);
         
         try {
             // Call the safeDivide method
             int result = safeDivide(a, b);
             System.out.println("Result: " + result);
         } catch (ArithmeticException e) {
             // Handle division by zero gracefully
             System.out.println("Caught exception: " + e.getMessage());
         }
     }
 }

 // Method to safely divide two integers
 public static int safeDivide(int a, int b) {
     // Check for divide by zero and throw ArithmeticException if true
     if (b == 0) {
         throw new ArithmeticException("Cannot divide by zero");
     }
     return a / b;  // Return the result of division
 }
}

//Expected output:
//Attempting to divide 55 by 2
//Result: 27
//Attempting to divide 38 by 0
//Caught exception: Cannot divide by zero
//Attempting to divide 92 by 8
//Result: 11
//...
