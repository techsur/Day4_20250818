package com.day4.declarationaccessmodifiers;


//✅ Interface with constant, abstract method, default method, and static method
interface MyInterface {
 // Constant (implicitly public, static, final)
 int CONSTANT = 100;

 // Abstract method
 void abstractMethod();

 // Default method
 default void defaultMethod() {
     System.out.println("Inside default method. Constant = " + CONSTANT);
 }

 // Static method
 static void staticMethod() {
     System.out.println("Inside static method of interface");
 }
}


//✅ Implementation class
class MyImplementation implements MyInterface {
 @Override
 public void abstractMethod() {
     System.out.println("Implemented abstractMethod()");
 }
}


public class Q182InterfaceDemo {
 public static void main(String[] args) {
     MyImplementation obj = new MyImplementation();

     // Call abstract method (implemented in class)
     obj.abstractMethod();

     // Call default method (from interface)
     obj.defaultMethod();

     // Call static method (via interface name)
     MyInterface.staticMethod();

     // Access constant
     System.out.println("Constant value: " + MyInterface.CONSTANT);
 }
}

/*
Key Points:
1. Interface members:
- CONSTANT → public static final (always).
- abstractMethod() → must be implemented by class.
- defaultMethod() → provides default implementation, can be overridden.
- staticMethod() → belongs to interface, not to instance.

2. Access:
- CONSTANT accessed via interface name.
- staticMethod() also via interface name.

Output:
Implemented abstractMethod()
Inside default method. Constant = 100
Inside static method of interface
Constant value: 100
*/
