package com.day4.mixed;

//232. Write an interface with a `default` method that may throw `RuntimeException` under some input; 
//implement and show caller catching the runtime exception.


public class Q232DefaultMethodRuntimeExceptionDemo {

 public static void main(String[] args) {
     // Create an instance of MyClass, which implements the MyInterface
     MyClass myClass = new MyClass();

     // Try calling the default method with a valid input
     try {
         System.out.println("Result with valid input: " + myClass.processInput("Valid"));
     } catch (RuntimeException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }

     // Try calling the default method with an invalid input that causes a RuntimeException
     try {
         System.out.println("Result with invalid input: " + myClass.processInput("Invalid"));
     } catch (RuntimeException e) {
         System.out.println("Caught exception: " + e.getMessage());
     }
 }

 // Interface with a default method that may throw a RuntimeException
 interface MyInterface {
     // Default method with some logic that may throw a RuntimeException
     default String processInput(String input) {
         if ("Invalid".equals(input)) {
             throw new RuntimeException("Invalid input received");
         }
         return "Processed: " + input;
     }
 }

 // Class implementing the interface
 static class MyClass implements MyInterface {
     // No need to override processInput() because the default method is already implemented
 }
}
