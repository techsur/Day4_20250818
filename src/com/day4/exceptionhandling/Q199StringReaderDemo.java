package com.day4.exceptionhandling;



//199. Implement a method that uses try-with-resources to read from a `StringReader` (simulate file); ensure resource is closed automatically.


import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class Q199StringReaderDemo {

 public static void main(String[] args) {
     // Example input string (simulating file content)
     String input = "Hello, world!\nWelcome to try-with-resources demo.\nThis is a sample text.";

     // Call the method to read from the StringReader
     readFromStringReader(input);
 }

 // Method to read from StringReader using try-with-resources
 public static void readFromStringReader(String input) {
     // Using try-with-resources to automatically close StringReader and BufferedReader
     try (StringReader stringReader = new StringReader(input);
          BufferedReader bufferedReader = new BufferedReader(stringReader)) {

         String line;
         // Read each line from the BufferedReader (simulating reading from a file)
         while ((line = bufferedReader.readLine()) != null) {
             System.out.println(line);
         }

     } catch (IOException e) {
         // Handle potential IOException during reading
         System.out.println("Error reading input: " + e.getMessage());
     }
 }
}

//Expected output:
//Hello, world!
//Welcome to try-with-resources demo.
//This is a sample text.
