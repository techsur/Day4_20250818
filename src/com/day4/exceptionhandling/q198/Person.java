package com.day4.exceptionhandling.q198;


//Person class with a method to set age
class Person {
 private int age;

 // Method to set age, throws InvalidAgeRuntimeException if age is less than 0
 public void setAge(int age) {
     if (age < 0) {
         // Throw custom unchecked exception if age is invalid
         throw new InvalidAgeRuntimeException("Age cannot be negative: " + age);
     }
     this.age = age;
 }

 // Method to get the person's age
 public int getAge() {
     return age;
 }
}