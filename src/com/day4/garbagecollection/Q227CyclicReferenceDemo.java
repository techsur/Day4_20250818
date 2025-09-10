package com.day4.garbagecollection;

//227. Create two classes referencing each other (cyclic references) 
//and show that GC still collects them after nulling external references 
//(allocate, null external refs, call `System.gc()`; optionally use `WeakReference` to verify).


import java.lang.ref.WeakReference;

public class Q227CyclicReferenceDemo {

 public static void main(String[] args) {
     // Create two objects with cyclic references
     MyClassA objA = new MyClassA();
     MyClassB objB = new MyClassB();

     // Establish the cyclic reference between the two objects
     objA.setB(objB); // objA holds a reference to objB
     objB.setA(objA); // objB holds a reference to objA

     // Print memory status before nullifying references
     System.out.println("Before nullifying references:");

     // Optionally, use WeakReferences to verify if they are GC'd later
     WeakReference<MyClassA> weakA = new WeakReference<>(objA);
     WeakReference<MyClassB> weakB = new WeakReference<>(objB);

     // Nullify the strong references (making the objects eligible for GC)
     objA = null;
     objB = null;

     // Suggest garbage collection
     System.gc();

     // Give the garbage collector some time to run
     try {
         Thread.sleep(1000); // Wait for garbage collection to possibly run
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Check if the objects were collected (using weak references)
     System.out.println("\nAfter GC:");
     if (weakA.get() == null) {
         System.out.println("MyClassA object has been garbage collected.");
     } else {
         System.out.println("MyClassA object is still alive.");
     }

     if (weakB.get() == null) {
         System.out.println("MyClassB object has been garbage collected.");
     } else {
         System.out.println("MyClassB object is still alive.");
     }
 }

 // MyClassA class with a reference to MyClassB
 static class MyClassA {
     private MyClassB b;

     public void setB(MyClassB b) {
         this.b = b;
     }

     // Finalize method for illustrating object cleanup
     @Override
     protected void finalize() {
         System.out.println("MyClassA is being finalized.");
     }
 }

 // MyClassB class with a reference to MyClassA
 static class MyClassB {
     private MyClassA a;

     public void setA(MyClassA a) {
         this.a = a;
     }

     // Finalize method for illustrating object cleanup
     @Override
     protected void finalize() {
         System.out.println("MyClassB is being finalized.");
     }
 }
}
