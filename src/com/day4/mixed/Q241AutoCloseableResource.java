package com.day4.mixed;

//Class that implements AutoCloseable with a non-public constructor
public class Q241AutoCloseableResource implements AutoCloseable {

 // Non-public constructor to prevent direct instantiation
 private Q241AutoCloseableResource() {
     System.out.println("Resource acquired.");
 }

 // Public static factory method to return an instance of AutoCloseable resource
 public static Q241AutoCloseableResource createResource() {
     return new Q241AutoCloseableResource();
 }

 // Implement the close() method from AutoCloseable
 @Override
 public void close() {
     System.out.println("Resource closed.");
 }

 // Example usage with try-with-resources
 public static void main(String[] args) {
     // Using try-with-resources to automatically close the resource after use
     try (Q241AutoCloseableResource resource = Q241AutoCloseableResource.createResource()) {
         // Do something with the resource
         System.out.println("Using the resource...");
     } catch (Exception e) {
         // Handle any exceptions that occur while using the resource
         e.printStackTrace();
     }
 }
}

/*
Expected Output:

Resource acquired.
Using the resource...
Resource closed.

Key Points:
1. **Non-Public Constructor**: The constructor of `Q241AutoCloseableResource` is private, so it cannot be instantiated directly from outside the class. This enforces controlled object creation via the factory method.
2. **Factory Method**: The `createResource()` method is a public static factory method that provides controlled access to instances of `Q241AutoCloseableResource`.
3. **AutoCloseable Interface**: By implementing `AutoCloseable`, the class provides the `close()` method, which is automatically called when the resource is no longer needed, particularly when used within a `try-with-resources` statement.
4. **Try-with-Resources**: In the `main` method, the `try-with-resources` statement ensures that the resource is closed automatically after usage, making resource management simpler and less error-prone.

Note: The `close()` method is called automatically when the try block exits, whether normally or due to an exception.
*/
