package com.day4.declarationaccessmodifiers.q189;

//Class 2: Car (in the same package and a subclass of Vehicle)
class Car extends Vehicle {
 // Constructor is protected and calls the superclass constructor (Vehicle)
 protected Car() {
     super(); // Calling the protected constructor of Vehicle
     System.out.println("Car constructor called");
 }
}