package com.day4.garbagecollection;

//220. Create objects with `PhantomReference` and `ReferenceQueue`; enqueue a phantom reference 
//and poll the queue to detect garbage collection. 


import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

public class Q220PhantomReferenceDemo {

 public static void main(String[] args) {
     // Create a ReferenceQueue to hold references of phantom objects that are enqueued
     ReferenceQueue<MyObject> queue = new ReferenceQueue<>();

     // Create an object and a phantom reference for it
     MyObject obj = new MyObject("Object 1");
     PhantomReference<MyObject> phantomRef = new PhantomReference<>(obj, queue);

     // At this point, the phantom reference is not enqueued yet
     System.out.println("Phantom reference created and added to queue (waiting for GC)");

     // Nullify the reference to the object so it becomes eligible for GC
     obj = null;

     // Call System.gc() to suggest garbage collection (though it's not guaranteed to run immediately)
     System.gc();

     // Poll the queue to check if the phantom reference has been enqueued (i.e., object is ready for GC)
     try {
         // We give some time for the GC to run
         Thread.sleep(1000);  // Wait for GC to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Poll the queue to detect if the object was garbage collected and the phantom reference enqueued
     if (phantomRef.isEnqueued()) {
         System.out.println("Object has been garbage collected, and phantom reference has been enqueued.");
     } else {
         System.out.println("Phantom reference has not been enqueued yet.");
     }

     // Poll the queue to actually retrieve the phantom reference
     if (queue.poll() != null) {
         System.out.println("Reference queue has received the phantom reference.");
     } else {
         System.out.println("Reference queue is empty.");
     }

     System.out.println("End of main method.");
 }

 // Simple class to simulate objects we want to track with PhantomReference
 static class MyObject {
     String name;

     // Constructor
     public MyObject(String name) {
         this.name = name;
         System.out.println(name + " created.");
     }

     // Override finalize (optional, for illustrative purposes, though it's not guaranteed to be called)
     @Override
     protected void finalize() {
         System.out.println(name + " is being finalized.");
     }
 }
}
