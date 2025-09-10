package com.day4.exceptionhandling;


//202. Write code that deliberately causes `NullPointerException` and catch it; in `finally` reset the variable to a valid value and continue execution.


public class Q202NullPointerDemo {

 public static void main(String[] args) {
     String str = null;

     try {
         // Deliberately causing NullPointerException by calling a method on a null object
         System.out.println(str.length());  // This will throw NullPointerException

     } catch (NullPointerException e) {
         // Catch the NullPointerException
         System.out.println("Caught exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
     } finally {
         // Finally block to reset the variable to a valid value
         System.out.println("Finally block: Resetting the variable.");
         str = "Valid String";  // Reset the variable to a valid value

         // Continue execution with the valid value
         System.out.println("Execution continues: " + str.length());  // Now this will work
     }

     // Continuing after the try-catch-finally block
     System.out.println("Program continues executing normally.");
 }
}

//Expected output:
//Caught exception: NullPointerException - null
//Finally block: Resetting the variable.
//Execution continues: 12
//Program continues executing normally.
