package com.day4.exceptionhandling;


//201. Demonstrate multi-catch: catch `FileNotFoundException | SecurityException` from a simulated file open (use `throw` to simulate).


import java.io.FileNotFoundException;

public class Q201MultiCatchDemo {

 public static void main(String[] args) {
     // Simulate file opening and throw exceptions
     try {
         simulateFileOpen("myfile.txt");

     } catch (FileNotFoundException | SecurityException e) {
         // Multi-catch block to handle both FileNotFoundException and SecurityException
         System.out.println("Caught exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
     }
 }

 // Simulate file open, throwing either FileNotFoundException or SecurityException
 public static void simulateFileOpen(String fileName) throws FileNotFoundException, SecurityException {
     if (fileName.equals("myfile.txt")) {
         // Simulate FileNotFoundException
         throw new FileNotFoundException("File " + fileName + " not found.");
     } else if (fileName.equals("restricted.txt")) {
         // Simulate SecurityException
         throw new SecurityException("Access to " + fileName + " is denied.");
     }
 }
}

//Expected output:
//Caught exception: FileNotFoundException - File myfile.txt not found.
