package com.day4.assertions;

//214. Implement a method that computes average of array elements and uses assertion to ensure array length > 0.


public class Q214AverageWithAssertionDemo {

 public static void main(String[] args) {
     // Test the average method with valid and invalid inputs
     int[] validArray = {10, 20, 30, 40, 50};
     System.out.println("Average: " + computeAverage(validArray));  // Valid array
     
     int[] emptyArray = {};
     System.out.println("Average: " + computeAverage(emptyArray));  // Invalid array (empty array)
 }

 // Method to compute the average of array elements, with an assertion to ensure array length > 0
 public static double computeAverage(int[] arr) {
     // Key Point 1: Assert that the array length is greater than 0
     // This assertion will only be checked if assertions are enabled at runtime.
     // If the array length is less than or equal to 0, an AssertionError will be thrown.
     assert arr.length > 0 : "Array length must be greater than 0"; // This will throw AssertionError if arr.length <= 0
     
     // Key Point 2: Compute and return the average of the array elements
     double sum = 0;
     for (int num : arr) {
         sum += num;  // Add each element to the sum
     }
     return sum / arr.length;  // Return the average (sum / number of elements)
 }
}
