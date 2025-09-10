package com.day4.mixed;

//235. Replace a `finalize()` resurrection demo with `java.lang.ref.Cleaner` usage:
//Register cleanup actions and show deterministic cleanup via Cleaner.

//235. Replace a `finalize()` resurrection demo with `java.lang.ref.Cleaner` usage:
//Register cleanup actions and show deterministic cleanup via Cleaner.


import java.lang.ref.Cleaner;

public class Q235CleanerDemo {

 public static void main(String[] args) {
     // Create an instance of Cleaner
     Cleaner cleaner = Cleaner.create();

     // Create a MyObject and register a cleanup action
     MyObject obj = new MyObject("MyObject");
     
     // Register the object with the cleaner to run cleanup when the object is unreachable
     cleaner.register(obj, new MyObjectCleanupAction(obj));

     // Now, nullify the reference to obj, making it eligible for garbage collection
     obj = null;

     // Suggest garbage collection
     System.gc();

     // Give some time for garbage collection to possibly run
     try {
         Thread.sleep(1000); // Allow time for GC to run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     System.out.println("End of main method.");
 }

 // MyObject class that holds some resource and needs cleanup
 static class MyObject {
     String name;

     // Constructor
     public MyObject(String name) {
         this.name = name;
         System.out.println(name + " created.");
     }
 }

 // MyObjectCleanupAction: A class that performs cleanup when MyObject is garbage collected
 static class MyObjectCleanupAction implements Runnable {
     private final MyObject obj;

     // Constructor
     public MyObjectCleanupAction(MyObject obj) {
         this.obj = obj;
     }

     // Cleanup action to perform when MyObject becomes unreachable
     @Override
     public void run() {
         System.out.println(obj.name + " is being cleaned up.");
     }
 }
}
