package com.day4.declarationaccessmodifiers.q190.pkg2;


import com.day4.declarationaccessmodifiers.q190.pkg1.MarkerAnnotation;

//Key Concept: Using Marker Annotations
//The class is annotated with `MarkerAnnotation` to mark it for specific processing or categorization.
@MarkerAnnotation
public class ClassA {
 public void display() {
     System.out.println("ClassA with MarkerAnnotation");
 }
}
