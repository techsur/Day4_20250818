package com.day4.mixed;

//236. Use reflection with `Class.isInstance()` and `instanceof` comparisons in code that handles `ClassNotFoundException` gracefully 
//(combine reflection + exceptions).


public class Q236ReflectionAndExceptionHandlingDemo {

 public static void main(String[] args) {
     // Class name to be loaded dynamically
     String className = "java.util.ArrayList";
     Object obj = new java.util.ArrayList<>(); // Example object to test isInstance and instanceof

     // Attempt to load the class and check instance compatibility
     try {
         // Using reflection to load the class
         Class<?> clazz = Class.forName(className);
         System.out.println("Class " + className + " loaded successfully.");

         // Check if the object is an instance of the loaded class using Class.isInstance()
         if (clazz.isInstance(obj)) {
             System.out.println("The object is an instance of the class " + className + " (via isInstance).");
         } else {
             System.out.println("The object is NOT an instance of the class " + className + " (via isInstance).");
         }

         // Check if the object is an instance of the class using instanceof (compile-time check)
         if (obj instanceof java.util.List) {
             System.out.println("The object is an instance of java.util.List (via instanceof).");
         } else {
             System.out.println("The object is NOT an instance of java.util.List (via instanceof).");
         }

     } catch (ClassNotFoundException e) {
         // Handle ClassNotFoundException gracefully
         System.out.println("Class " + className + " could not be found. Please check the class name.");
     } catch (Exception e) {
         // Catch other potential exceptions
         e.printStackTrace();
     }
 }
}
