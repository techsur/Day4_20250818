package com.day4.declarationaccessmodifiers.q189;



public class Q189Main {
 public static void main(String[] args) {
     // Creating an object of Vehicle - works in the same package
     Vehicle vehicle = new Vehicle(); // Allowed in the same package
     
     // Creating an object of Car - works as Car is a subclass of Vehicle
     Car car = new Car(); // Allowed because Car extends Vehicle

     // Creating an object of Bus - does NOT work, as it's not related to Vehicle
     Bus bus = new Bus(); // Allowed because it's a public constructor
 }
}

/* 
 Key Question:
 - Can a class with a protected constructor be instantiated in the same package or by a subclass?

 Key Points:
 1. A `protected` constructor can be accessed by classes within the same package.
 2. A `protected` constructor can be accessed by subclasses (even if they are in different packages).
 3. Non-subclasses in the same package cannot instantiate the class with a `protected` constructor unless they are allowed by access control.

 Expected Output:
 Vehicle constructor called
 Vehicle constructor called
 Car constructor called
*/