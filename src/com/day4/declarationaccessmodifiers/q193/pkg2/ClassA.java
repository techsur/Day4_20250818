package com.day4.declarationaccessmodifiers.q193.pkg2;



public class ClassA {
 // Instance of ClassB to demonstrate circular dependency
 private ClassB classB;

 public ClassA() {
     // Creating an instance of ClassB inside ClassA constructor
     classB = new ClassB(this);
 }

 // Method to demonstrate functionality
 public void display() {
     System.out.println("ClassA is calling ClassB from its constructor.");
     classB.display();
 }

 // Method to get ClassB instance
 public ClassB getClassB() {
     return classB;
 }
}
