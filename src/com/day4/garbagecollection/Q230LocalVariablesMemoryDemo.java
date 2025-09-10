package com.day4.garbagecollection;

//230. Create a demo showing how local variables in a long method keep objects alive;
//refactor code to limit scope (extra block `{ ... }`) so objects become eligible for GC earlier
//and measure memory difference with `Runtime` calls.


public class Q230LocalVariablesMemoryDemo {

 public static void main(String[] args) {
     // Measure memory before creating objects
     long beforeMemory = Runtime.getRuntime().freeMemory();
     System.out.println("Memory before object creation: " + beforeMemory / (1024 * 1024) + " MB");

     // Call the method with a long scope (objects will remain alive during the whole method execution)
     createObjectsLongScope();

     // Measure memory after method execution
     long afterMemory = Runtime.getRuntime().freeMemory();
     System.out.println("Memory after long method execution: " + afterMemory / (1024 * 1024) + " MB");

     // Refactor the method to limit the scope of the objects (shorter life cycle)
     long beforeRefactorMemory = Runtime.getRuntime().freeMemory();
     System.out.println("\nMemory before refactored method: " + beforeRefactorMemory / (1024 * 1024) + " MB");

     // Call the refactored method
     createObjectsLimitedScope();

     // Measure memory after refactored method execution
     long afterRefactorMemory = Runtime.getRuntime().freeMemory();
     System.out.println("Memory after refactored method execution: " + afterRefactorMemory / (1024 * 1024) + " MB");

     // Print the difference in memory usage
     System.out.println("\nMemory difference before and after long method execution: "
             + (beforeMemory - afterMemory) / (1024 * 1024) + " MB");
     System.out.println("Memory difference before and after refactored method execution: "
             + (beforeRefactorMemory - afterRefactorMemory) / (1024 * 1024) + " MB");
 }

 // Method with long scope, objects are kept alive during the whole method execution
 public static void createObjectsLongScope() {
     for (int i = 0; i < 100000; i++) {
         MyObject obj = new MyObject("Object " + i);
         // The object `obj` is not eligible for GC until the method execution is complete
     }
 }

 // Refactored method where the scope of the objects is limited (becomes eligible for GC sooner)
 public static void createObjectsLimitedScope() {
     for (int i = 0; i < 100000; i++) {
         // Limiting scope: the object will be eligible for GC immediately after this block
         {
             MyObject obj = new MyObject("Object " + i);
         }
     }
 }

 // MyObject class that simulates a large object
 static class MyObject {
     String name;

     public MyObject(String name) {
         this.name = name;
         // Simulate some large data
         byte[] data = new byte[1024]; // 1 KB of data
     }

     // Optional: Override finalize() for illustrative purposes (not guaranteed to be called in modern Java)
     @Override
     protected void finalize() {
         System.out.println(name + " is being finalized.");
     }
 }
}
