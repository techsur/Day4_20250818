package com.day4.declarationaccessmodifiers.q193.pkg1;

import com.day4.declarationaccessmodifiers.q193.pkg2.ClassA;

public class Q193CircularDependencyDemo {
 public static void main(String[] args) {
     // Creating an instance of ClassA, which will create ClassB as well
     ClassA classA = new ClassA();
     classA.display();  // Calls ClassA's display method, which calls ClassB's display method
 }
}

/*
 Key Concept:
 - Circular Dependency: This occurs when two classes depend on each other, creating a cycle.
 - In this example, ClassA and ClassB reference each other through their constructors.
 
 Expected Output:
 ClassA is calling ClassB from its constructor.
 ClassB is calling ClassA from its constructor.
 ClassA is calling ClassB from its constructor.
 ClassB is calling ClassA from its constructor.
 ...
*/
