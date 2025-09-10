package com.day4.garbagecollection;

//229. Use `ManagementFactory.getMemoryMXBean()` to print heap memory usage before and after creating and discarding objects; 
//show change in used memory.


import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

public class Q229MemoryUsageDemo {

 public static void main(String[] args) {
     // Get the MemoryMXBean to monitor memory usage
     MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();

     // Print initial heap memory usage
     printMemoryUsage("Initial Memory Usage");

     // Create a large number of objects to simulate memory allocation
     for (int i = 0; i < 1000000; i++) {
         new MyObject("Object " + i);
         // You can also keep track of objects in an array or list, but here we're discarding them immediately
     }

     // Print memory usage after creating objects
     printMemoryUsage("After Creating Objects");

     // Suggest garbage collection
     System.gc();

     // Wait for garbage collection to possibly run
     try {
         Thread.sleep(1000); // Allow time for garbage collection to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Print memory usage after garbage collection
     printMemoryUsage("After Garbage Collection");
 }

 // Method to print the current heap memory usage
 private static void printMemoryUsage(String label) {
     MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
     MemoryUsage heapMemoryUsage = memoryMXBean.getHeapMemoryUsage();

     // Get used memory in the heap
     long usedMemory = heapMemoryUsage.getUsed();
     long maxMemory = heapMemoryUsage.getMax();

     // Print the memory usage details
     System.out.println(label + ":");
     System.out.println("Heap Memory - Used: " + (usedMemory / (1024 * 1024)) + " MB");
     System.out.println("Heap Memory - Max: " + (maxMemory / (1024 * 1024)) + " MB");
     System.out.println("-------------");
 }

 // MyObject class to simulate large object creation
 static class MyObject {
     String name;

     // Constructor that simulates a large object by holding a large byte array
     public MyObject(String name) {
         this.name = name;
         byte[] largeData = new byte[1024 * 10]; // 10 KB array to simulate "large" data
     }
 }
}
