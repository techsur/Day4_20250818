package com.day4.garbagecollection;

//223. Create a memory pressure simulation that allocates many large byte arrays in a loop, catches `OutOfMemoryError`, 
//and gracefully frees some references and continues.



import java.util.ArrayList;
import java.util.List;

public class Q223MemoryPressureDemo {

 public static void main(String[] args) {
     // List to hold references to allocated byte arrays
     List<byte[]> allocatedMemory = new ArrayList<>();

     // Total number of allocations to simulate memory pressure
     int allocationCount = 1000;

     // Size of each allocated byte array (1 MB in this example)
     int arraySize = 1024 * 1024; // 1 MB

     // Simulate memory pressure
     for (int i = 0; i < allocationCount; i++) {
         try {
             // Allocate a large byte array (1 MB in this case)
             byte[] byteArray = new byte[arraySize];
             allocatedMemory.add(byteArray); // Keep track of the reference
             
             // Print message to show allocation progress
             if (i % 100 == 0) {
                 System.out.println("Allocated " + (i + 1) + " MB");
             }

         } catch (OutOfMemoryError e) {
             // Catch OutOfMemoryError and handle memory pressure
             System.out.println("Out of memory! Freeing up some memory...");

             // Free some memory by clearing references to earlier allocated arrays
             // (Simulating a memory cleanup process)
             allocatedMemory.subList(0, allocatedMemory.size() / 2).clear();

             // Print the new size of allocated memory list
             System.out.println("Freed up some memory. Current allocations: " + allocatedMemory.size());

             // Continue with the next allocation attempt
             System.gc(); // Suggest garbage collection to help free memory
         }
     }

     // Print final status after simulation
     System.out.println("Memory pressure simulation completed.");
 }
}
