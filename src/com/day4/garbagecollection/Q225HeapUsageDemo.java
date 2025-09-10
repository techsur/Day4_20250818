package com.day4.garbagecollection;

//225. Write a program that creates a large number of small objects in a tight loop and prints heap usage 
//using `Runtime.getRuntime().freeMemory()` periodically.


public class Q225HeapUsageDemo {

 public static void main(String[] args) {
     // Number of small objects to create
     int numObjects = 1000000;

     // Array to hold small objects
     SmallObject[] objects = new SmallObject[numObjects];

     // Create small objects in a tight loop and print heap usage periodically
     for (int i = 0; i < numObjects; i++) {
         // Create a new SmallObject and store it in the array
         objects[i] = new SmallObject(i);

         // Every 10000 iterations, print the heap usage (free memory)
         if (i % 10000 == 0) {
             printHeapUsage(i);
         }
     }

     // Final heap usage after object creation
     printHeapUsage(numObjects);
 }

 // Method to print the current heap usage
 private static void printHeapUsage(int count) {
     // Get the free memory in the JVM
     long freeMemory = Runtime.getRuntime().freeMemory();
     long totalMemory = Runtime.getRuntime().totalMemory();
     long usedMemory = totalMemory - freeMemory;

     System.out.println("After creating " + count + " objects:");
     System.out.println("Total Memory: " + totalMemory / (1024 * 1024) + " MB");
     System.out.println("Used Memory: " + usedMemory / (1024 * 1024) + " MB");
     System.out.println("Free Memory: " + freeMemory / (1024 * 1024) + " MB");
     System.out.println("-------------");
 }

 // SmallObject class representing a small object that holds a single integer
 static class SmallObject {
     int value;

     // Constructor that assigns a value to the object
     public SmallObject(int value) {
         this.value = value;
     }
 }
}
