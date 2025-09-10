package com.day4.declarationaccessmodifiers;

//173. Program to declare two top-level classes in one file
//Key Points:
//1. Only one class can be public per source file.
//2. The public class name must match the filename.
//3. The other class is package-private (no modifier).
//4. Compile normally: javac Q173TwoClasses.java
//5. Run: java Q173TwoClasses

//Save this file as Q173TwoClasses.java
public class Q173TwoClasses {
 public static void main(String[] args) {
     System.out.println("Main method inside public class.");
     HelperClass helper = new HelperClass();
     helper.display();
 }
}

//Package-private (default access) class
class HelperClass {
 void display() {
     System.out.println("Hello from HelperClass (package-private).");
 }
}

/*
Example Run:
Output:
Main method inside public class.
Hello from HelperClass (package-private).
*/
