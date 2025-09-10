package com.day4.declarationaccessmodifiers.q191.pkg1;


import com.day4.declarationaccessmodifiers.q191.pkg2.Animal;
import com.day4.declarationaccessmodifiers.q191.pkg2.Cat;
import com.day4.declarationaccessmodifiers.q191.pkg2.Dog;

/*
 //191. Create an abstract class with an abstract method and a concrete method;
 //derive two subclasses implementing the abstract method differently;
 //demonstrate polymorphism.

 Key Concept:
 - Polymorphism: The ability to treat objects of different subclasses as objects of a common superclass.
 - In this case, the `sound()` method is called on an `Animal` reference, but the correct implementation is executed depending on the actual object type (i.e., Dog or Cat).
*/

public class Q191AnimalSoundDemo {
 public static void main(String[] args) {
     // Polymorphism: Using the Animal type to refer to different subclasses

     // Create a Dog object
     Animal myDog = new Dog();
     myDog.sound(); // Calls Dog's implementation of sound()
     myDog.sleep(); // Calls the concrete method from the Animal class

     // Create a Cat object
     Animal myCat = new Cat();
     myCat.sound(); // Calls Cat's implementation of sound()
     myCat.sleep(); // Calls the concrete method from the Animal class
 }
}

/*
 Expected Output:
 The dog barks.
 The animal is sleeping.
 The cat meows.
 The animal is sleeping.
*/
