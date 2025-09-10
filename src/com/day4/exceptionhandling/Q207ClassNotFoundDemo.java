package com.day4.exceptionhandling;

//207. Write code that attempts to load a class by name using `Class.forName("non.existent.Class")` and handle `ClassNotFoundException`.


public class Q207ClassNotFoundDemo {

 public static void main(String[] args) {
     // Attempt to load a non-existent class by name
     try {
         // Try to load a class that doesn't exist
         Class.forName("non.existent.Class");
         System.out.println("Class loaded successfully.");
     } catch (ClassNotFoundException e) {
         // Handle ClassNotFoundException if the class is not found
         System.out.println("Caught exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
     }
 }
}

//Expected output:
//Caught exception: ClassNotFoundException - non.existent.Class
