package com.day4.declarationaccessmodifiers.q190.pkg2;



import com.day4.declarationaccessmodifiers.q190.pkg1.MarkerAnnotation;

//Key Concept: Using Marker Annotations
//ClassB is also annotated with the `MarkerAnnotation`, marking it for specific processing.
@MarkerAnnotation
public class ClassB {
 public void display() {
     System.out.println("ClassB with MarkerAnnotation");
 }
}
