package com.day4.exceptionhandling;



//200. Write nested try-catch blocks where inner catches `NumberFormatException` and outer catches any `RuntimeException`; demonstrate which block handles what input.



public class Q200NestedTryCatchDemo {

 public static void main(String[] args) {
     // Test input to demonstrate inner and outer try-catch handling
     String[] inputs = {"123", "abc", "45a", null};

     for (String input : inputs) {
         try {
             // Outer try-catch block to catch any RuntimeException
             try {
                 // Inner try-catch block to catch NumberFormatException
                 System.out.println("Processing input: " + input);
                 int number = Integer.parseInt(input);  // Attempt to convert the string to an integer
                 System.out.println("Valid number: " + number);

             } catch (NumberFormatException e) {
                 // Inner block: This block handles NumberFormatException
                 System.out.println("Inner catch: Invalid number format: " + input);

             }
         } catch (RuntimeException e) {
             // Outer block: This block handles any RuntimeException
             System.out.println("Outer catch: RuntimeException occurred for input: " + input);
         }
     }
 }
}

//Expected output:
//Processing input: 123
//Valid number: 123
//Processing input: abc
//Inner catch: Invalid number format: abc
//Processing input: 45a
//Inner catch: Invalid number format: 45a
//Processing input: null
//Outer catch: RuntimeException occurred for input: null
