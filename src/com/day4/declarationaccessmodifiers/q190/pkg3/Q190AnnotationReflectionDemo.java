package com.day4.declarationaccessmodifiers.q190.pkg3;


import com.day4.declarationaccessmodifiers.q190.pkg1.MarkerAnnotation;
import com.day4.declarationaccessmodifiers.q190.pkg2.ClassA;
import com.day4.declarationaccessmodifiers.q190.pkg2.ClassB;
import com.day4.declarationaccessmodifiers.q190.pkg2.ClassC;

public class Q190AnnotationReflectionDemo {
 public static void main(String[] args) {
     // Simulate a list of classes to check for annotations
     Class<?>[] classes = { ClassA.class, ClassB.class, ClassC.class };

     // Loop through the classes and check for the presence of the MarkerAnnotation
     for (Class<?> cls : classes) {
         // Corrected: Use fully qualified class name for MarkerAnnotation
         if (cls.isAnnotationPresent(MarkerAnnotation.class)) {
             System.out.println(cls.getSimpleName() + " has MarkerAnnotation");
         } else {
             System.out.println(cls.getSimpleName() + " does NOT have MarkerAnnotation");
         }
     }
 }
}

/*
 Expected Output:
 ClassA has MarkerAnnotation
 ClassB has MarkerAnnotation
 ClassC does NOT have MarkerAnnotation
*/
