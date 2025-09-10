package com.day4.exceptionhandling;

//210. Implement resource cleanup with `try-finally` (without try-with-resources) for a custom resource class (implement `close()` and call in finally).


//Custom resource class that implements AutoCloseable interface
class CustomResource implements AutoCloseable {
 // Constructor to simulate resource acquisition
 public CustomResource() {
     System.out.println("Custom resource acquired.");
 }

 // Method to simulate some resource usage
 public void useResource() {
     System.out.println("Using the custom resource.");
 }

 // Implementing the close() method for cleanup
 @Override
 public void close() {
     System.out.println("Cleaning up the custom resource.");
 }
}

public class Q210ResourceCleanupDemo {

 public static void main(String[] args) {
     // Using try-finally block for resource cleanup without try-with-resources
     CustomResource resource = null;

     try {
         // Acquire the custom resource
         resource = new CustomResource();
         
         // Use the resource
         resource.useResource();
     } catch (Exception e) {
         System.out.println("An error occurred: " + e.getMessage());
     } finally {
         // Ensure the resource is closed in the finally block
         if (resource != null) {
             resource.close();
         }
     }
 }
}

//Expected output:
//Custom resource acquired.
//Using the custom resource.
//Cleaning up the custom resource.
