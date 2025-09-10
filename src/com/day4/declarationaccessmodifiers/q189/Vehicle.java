package com.day4.declarationaccessmodifiers.q189;



/*
Question 189:
Write two classes using `protected` constructors and show which classes can instantiate them 
(same package and subclasses).
*/

//Class 1: Vehicle (in the same package)
class Vehicle {
// Constructor is protected, so it can only be accessed within the same package or by subclasses
protected Vehicle() {
    System.out.println("Vehicle constructor called");
}
}