package com.day4.mixed.q237.pkg1;



//File: A/BaseClass.java
//package A;

public class BaseClass {
 protected String name;

 // Protected constructor, accessible within package A and subclasses
 protected BaseClass(String name) {
     this.name = name;
     System.out.println("BaseClass constructor: " + name);
 }

 // Companion factory method in the base class
 public static BaseClass createInstance(String name) {
     // This factory can control object creation
     if (name != null && !name.isEmpty()) {
         return new BaseClass(name);  // Controlled creation in the factory
     }
     throw new IllegalArgumentException("Invalid name");
 }

 // A simple method to demonstrate the functionality of the object
 public void display() {
     System.out.println("BaseClass display: " + name);
 }
}
