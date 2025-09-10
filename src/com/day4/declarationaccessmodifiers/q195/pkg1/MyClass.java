package com.day4.declarationaccessmodifiers.q195.pkg1;

import com.day4.declarationaccessmodifiers.q195.pkg2.MyInterface;

public class MyClass implements MyInterface {
 public static void main(String[] args) {
     MyClass myClass = new MyClass();
     
     // Calling the default methods from the interface
     myClass.greetUser("Alice");
     myClass.greetAdmin("Bob");
 }
}
