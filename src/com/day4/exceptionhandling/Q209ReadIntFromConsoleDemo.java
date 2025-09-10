package com.day4.exceptionhandling;

//209. Write a method `readIntFromConsole()` that prompts using `Scanner` and keeps prompting until a valid int is entered (handle `InputMismatchException`).


import java.util.Scanner;
import java.util.InputMismatchException;

public class Q209ReadIntFromConsoleDemo {

 public static void main(String[] args) {
     // Call the method to read an integer from the console
     int validInput = readIntFromConsole();
     System.out.println("You entered a valid integer: " + validInput);
 }

 // Method to read an integer from console and keep prompting until a valid input is entered
 public static int readIntFromConsole() {
     Scanner scanner = new Scanner(System.in);
     int result = 0;
     
     // Loop until a valid integer is entered
     while (true) {
         try {
             System.out.print("Please enter a valid integer: ");
             result = scanner.nextInt();  // Attempt to read an integer
             break;  // Exit the loop if input is valid
         } catch (InputMismatchException e) {
             // Handle invalid input (not an integer)
             System.out.println("Invalid input! Please enter a valid integer.");
             scanner.nextLine();  // Clear the buffer to avoid infinite loop
         }
     }
     
     return result;
 }
}

//Expected output:
//Please enter a valid integer: abc
//Invalid input! Please enter a valid integer.
//Please enter a valid integer: 45
//You entered a valid integer: 45
