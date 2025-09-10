package com.day4.declarationaccessmodifiers.q189;

//Class 3: Bus (in the same package, not a subclass of Vehicle)
class Bus {
 public Bus() {
     // Cannot instantiate Vehicle here because Vehicle has a protected constructor
     // Vehicle vehicle = new Vehicle(); // This would cause a compile-time error.
 }
}