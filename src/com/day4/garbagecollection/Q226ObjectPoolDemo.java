package com.day4.garbagecollection;

//226. Implement a simple object pool that reuses objects; show how avoiding repeated allocations helps reduce GC churn 
//(measure by printing counts, not actual JVM metrics).


public class Q226ObjectPoolDemo {

 public static void main(String[] args) {
     // Create a pool with a maximum of 5 objects
     ObjectPool pool = new ObjectPool(5);

     // Simulate object usage and reuse from the pool
     for (int i = 0; i < 20; i++) {
         // Get an object from the pool
         MyObject obj = pool.getObject();

         // Simulate using the object
         System.out.println("Using object with value: " + obj.value);

         // Return the object to the pool
         pool.returnObject(obj);
     }

     // Show the total allocations and reuses
     System.out.println("\nTotal Allocations: " + pool.getAllocations());
     System.out.println("Total Reuses: " + pool.getReuses());
 }

 // MyObject class to represent the objects being pooled
 static class MyObject {
     int value;

     // Constructor to initialize the object with a value
     public MyObject(int value) {
         this.value = value;
     }
 }

 // ObjectPool class to manage a pool of reusable objects
 static class ObjectPool {
     private MyObject[] pool; // The pool to hold objects
     private boolean[] available; // Tracks availability of objects
     private int size; // The size of the pool
     private int allocationCount = 0; // Total number of allocations
     private int reuseCount = 0; // Total number of reuses

     // Constructor to initialize the pool
     public ObjectPool(int size) {
         this.size = size;
         pool = new MyObject[size];
         available = new boolean[size];

         // Pre-allocate objects and add them to the pool
         for (int i = 0; i < size; i++) {
             pool[i] = new MyObject(i); // Create a new object
             available[i] = true; // Mark the object as available
             allocationCount++; // Track the allocation
         }
     }

     // Get an object from the pool
     public MyObject getObject() {
         // Look for an available object in the pool
         for (int i = 0; i < size; i++) {
             if (available[i]) {
                 available[i] = false; // Mark the object as unavailable
                 reuseCount++; // Track the reuse
                 return pool[i]; // Return the object
             }
         }
         // If no objects are available, create a new one (this shouldn't happen in this simple implementation)
         MyObject obj = new MyObject(size);
         allocationCount++; // Track the allocation
         return obj;
     }

     // Return an object to the pool
     public void returnObject(MyObject obj) {
         // Find the object in the pool and mark it as available
         for (int i = 0; i < size; i++) {
             if (pool[i] == obj) {
                 available[i] = true; // Mark as available for reuse
                 return;
             }
         }
     }

     // Get the total number of allocations
     public int getAllocations() {
         return allocationCount;
     }

     // Get the total number of reuses
     public int getReuses() {
         return reuseCount;
     }
 }
}
