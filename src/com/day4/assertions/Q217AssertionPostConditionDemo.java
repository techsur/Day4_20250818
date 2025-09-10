package com.day4.assertions;

//217. Use assertions to check post-conditions: after sorting an array, assert that every element ≤ next element.


import java.util.Arrays;

public class Q217AssertionPostConditionDemo {

 public static void main(String[] args) {
     // Example array with random order
     int[] arr = {5, 3, 8, 1, 2};

     // Print original array
     System.out.println("Original array: " + Arrays.toString(arr));

     // Sort the array
     Arrays.sort(arr);
     System.out.println("Sorted array: " + Arrays.toString(arr));

     // Key Point: Assert post-condition to ensure array is sorted
     // After sorting, every element should be less than or equal to the next element.
     assert isSorted(arr) : "Array is not sorted correctly"; // This will trigger if array is not sorted

     System.out.println("Post-condition assertion passed: The array is sorted.");
 }

 // Method to check if the array is sorted (post-condition check)
 public static boolean isSorted(int[] arr) {
     // Check if every element is <= next element
     for (int i = 0; i < arr.length - 1; i++) {
         if (arr[i] > arr[i + 1]) {
             return false; // If any element is greater than the next, return false
         }
     }
     return true; // Array is sorted if no elements are greater than the next
 }
}
