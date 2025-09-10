package com.day4.declarationaccessmodifiers.q191.pkg2;


/*
 Key Concept:
 - Abstract Class: A class that cannot be instantiated directly and contains both abstract and concrete methods.
 - The abstract method `sound()` must be implemented by the subclasses, while the concrete method `sleep()` is inherited by subclasses.
*/

public abstract class Animal {
 // Abstract method (must be implemented by subclasses)
 public abstract void sound();

 // Concrete method (already implemented in the abstract class)
 public void sleep() {
     System.out.println("The animal is sleeping.");
 }
}
