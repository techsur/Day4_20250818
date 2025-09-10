package com.day4.exceptionhandling;


//196. Write a method that reads integers from an array of strings and returns the sum; skip invalid numbers using try-catch for `NumberFormatException`.


public class Q196SumOfIntegers {
 
 // Method to sum valid integers from an array of strings
 public static int sumOfIntegers(String[] strArray) {
     int sum = 0;
     
     // Iterate through each element in the array
     for (String str : strArray) {
         try {
             // Try to parse the string as an integer and add to the sum
             sum += Integer.parseInt(str);
         } catch (NumberFormatException e) {
             // If the string is not a valid integer, skip it
             System.out.println("Skipping invalid number: " + str);
         }
     }
     return sum;
 }
 
 public static void main(String[] args) {
     // Test data
     String[] inputArray = {"10", "20", "invalid", "30", "40a", "50"};
     
     // Call the method and print the result
     int result = sumOfIntegers(inputArray);
     System.out.println("The sum of valid integers is: " + result);
 }
}

//Expected output:
//Skipping invalid number: invalid
//Skipping invalid number: 40a
//The sum of valid integers is: 150
