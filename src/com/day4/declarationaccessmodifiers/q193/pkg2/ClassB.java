package com.day4.declarationaccessmodifiers.q193.pkg2;



public class ClassB {
 // Instance of ClassA to demonstrate circular dependency
 private ClassA classA;

 public ClassB(ClassA classA) {
     // Creating an instance of ClassA inside ClassB constructor
     this.classA = classA;
 }

 // Method to demonstrate functionality
 public void display() {
     System.out.println("ClassB is calling ClassA from its constructor.");
     classA.display();
 }

 // Method to get ClassA instance
 public ClassA getClassA() {
     return classA;
 }
}
