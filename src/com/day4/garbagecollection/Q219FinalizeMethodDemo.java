package com.day4.garbagecollection;

//219. Write a class with a `finalize()` method that prints a message; create many instances in a loop and nullify references;
//call `System.gc()` and observe (note: modern JVMs may not call finalize reliably — include comment in code).


public class Q219FinalizeMethodDemo {

 public static void main(String[] args) {
     // Create many instances of MyClass in a loop and nullify references
     for (int i = 0; i < 10; i++) {
         MyClass obj = new MyClass(i);
         obj = null;  // Nullify the reference to make the object eligible for GC
     }

     // Suggest garbage collection
     System.gc();

     // Sleep to allow GC to potentially run
     try {
         Thread.sleep(1000); // Allow time for GC to work
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     // Message indicating the end of the program
     System.out.println("End of main method.");
 }

 // MyClass with a finalize method
 static class MyClass {
     int id;

     // Constructor
     public MyClass(int id) {
         this.id = id;
         System.out.println("MyClass object created with id: " + id);
     }

     // Finalize method that will be called by the garbage collector
     @Override
     protected void finalize() {
         // This method is called just before the object is garbage collected
         System.out.println("MyClass object with id " + id + " is being finalized.");
     }
 }
}
