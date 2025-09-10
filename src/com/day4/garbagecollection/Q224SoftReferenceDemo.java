package com.day4.garbagecollection;

//224. Demonstrate `SoftReference` use: hold large objects via `SoftReference`, simulate memory pressure,
//and show that `get()` may return null after GC under pressure (best-effort simulation).


import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;

public class Q224SoftReferenceDemo {

 public static void main(String[] args) {
     // List to hold soft references
     List<SoftReference<MyLargeObject>> softCache = new ArrayList<>();

     // Simulate memory pressure by allocating large objects
     for (int i = 0; i < 10; i++) {
         MyLargeObject obj = new MyLargeObject("Object " + i);

         // Create a SoftReference to the object and add it to the cache
         SoftReference<MyLargeObject> softRef = new SoftReference<>(obj);
         softCache.add(softRef);

         // Nullify the strong reference to make the object eligible for garbage collection
         obj = null;

         // Print memory status before GC
         System.out.println("SoftReference added for Object " + i);
     }

     // Simulate memory pressure (allocate a lot of memory) and suggest garbage collection
     System.out.println("Simulating memory pressure...");
     simulateMemoryPressure();

     // Suggest garbage collection
     System.gc();

     // Give some time for GC to run
     try {
         Thread.sleep(1000); // Wait for garbage collection to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Check if the objects are still in the cache (if they weren't garbage collected)
     System.out.println("\nChecking if objects are still available after GC:");
     for (int i = 0; i < softCache.size(); i++) {
         SoftReference<MyLargeObject> softRef = softCache.get(i);
         MyLargeObject obj = softRef.get();  // Try to get the object

         if (obj == null) {
             System.out.println("Object " + i + " has been garbage collected.");
         } else {
             System.out.println("Object " + i + " is still available.");
         }
     }
 }

 // Simulate memory pressure by allocating a lot of memory
 public static void simulateMemoryPressure() {
     List<byte[]> memoryFiller = new ArrayList<>();
     for (int i = 0; i < 100; i++) {
         // Allocate 1MB chunks to simulate memory pressure
         memoryFiller.add(new byte[1024 * 1024]);  // 1 MB
     }
     System.out.println("Allocated memory to simulate pressure.");
 }

 // MyLargeObject class to simulate a large object being cached
 static class MyLargeObject {
     String name;

     // Constructor that simulates a large object
     public MyLargeObject(String name) {
         this.name = name;
         // Simulate some large data by allocating a large byte array
         byte[] largeData = new byte[1024 * 1024];  // 1 MB of data
         System.out.println(name + " created.");
     }
 }
}
